
package com.stylestore.controller;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import com.stylestore.dao.CartDAO;
import com.stylestore.dao.CartItemDAO;
import com.stylestore.dao.OrderDAO;
import com.stylestore.dao.ProductDAO;
import com.stylestore.dao.ProductVariantDAO;

import com.stylestore.dao.impl.CartDAOImpl;
import com.stylestore.dao.impl.CartItemDAOImpl;
import com.stylestore.dao.impl.OrderDAOImpl;
import com.stylestore.dao.impl.ProductDAOImpl;
import com.stylestore.dao.impl.ProductVariantDAOImpl;

import com.stylestore.model.Cart;
import com.stylestore.model.CartItem;
import com.stylestore.model.Order;
import com.stylestore.model.OrderItem;
import com.stylestore.model.Product;
import com.stylestore.model.ProductVariant;

@WebServlet("/place-order")
public class PlaceOrderServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private CartDAO cartDAO;
    private CartItemDAO cartItemDAO;
    private ProductDAO productDAO;
    private ProductVariantDAO variantDAO;
    private OrderDAO orderDAO;

    @Override
    public void init() {

        cartDAO = new CartDAOImpl();
        cartItemDAO = new CartItemDAOImpl();
        productDAO = new ProductDAOImpl();
        variantDAO = new ProductVariantDAOImpl();
        orderDAO = new OrderDAOImpl();
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        // Check login
        if (session == null || session.getAttribute("userId") == null) {

            response.sendRedirect(
                request.getContextPath() + "/login"
            );
            return;
        }

        int userId = (Integer) session.getAttribute("userId");

        // Read delivery details
        String fullName = getValue(request, "fullName");
        String phone = getValue(request, "phone");
        String pincode = getValue(request, "pincode");
        String address = getValue(request, "address");
        String city = getValue(request, "city");
        String state = getValue(request, "state");
        String country = getValue(request, "country");
        String paymentMethod = getValue(request, "paymentMethod");

        // Validate delivery details
        if (fullName.isEmpty() || phone.isEmpty()
                || pincode.isEmpty() || address.isEmpty()
                || city.isEmpty() || state.isEmpty()
                || country.isEmpty()) {

            setError(session, "Please fill in all delivery details.");
            response.sendRedirect(request.getContextPath() + "/checkout");
            return;
        }

        if (!pincode.matches("\\d{6}")) {

            setError(session, "Please enter a valid 6-digit pincode.");
            response.sendRedirect(request.getContextPath() + "/checkout");
            return;
        }

        // Only COD is currently supported for placing orders
        if (!"COD".equals(paymentMethod)) {

            setError(session, "Please select Cash on Delivery.");
            response.sendRedirect(request.getContextPath() + "/checkout");
            return;
        }

        Cart cart = cartDAO.getCartByUserId(userId);

        if (cart == null) {

            setError(session, "Your cart is empty.");
            response.sendRedirect(request.getContextPath() + "/cart");
            return;
        }

        List<CartItem> cartItems =
                cartItemDAO.getCartItems(cart.getCartId());

        if (cartItems == null || cartItems.isEmpty()) {

            setError(session, "Your cart is empty.");
            response.sendRedirect(request.getContextPath() + "/cart");
            return;
        }

        BigDecimal totalAmount = BigDecimal.ZERO;

        List<OrderItem> orderItems = new ArrayList<>();
        List<CartItem> itemsToProcess = new ArrayList<>();

        // Validate products and stock, and calculate total
        for (CartItem cartItem : cartItems) {

            ProductVariant variant =
                    variantDAO.getVariantById(cartItem.getVariantId());

            if (variant == null) {

                setError(session, "A product in your cart is no longer available.");
                response.sendRedirect(request.getContextPath() + "/cart");
                return;
            }

            Product product =
                    productDAO.getProductById(variant.getProductId());

            if (product == null || !product.isActive()) {

                setError(session, "A product in your cart is no longer available.");
                response.sendRedirect(request.getContextPath() + "/cart");
                return;
            }

            if (cartItem.getQuantity() <= 0
                    || !variantDAO.isStockAvailable(
                            variant.getVariantId(),
                            cartItem.getQuantity())) {

                setError(session,
                        "Insufficient stock for " + product.getProductName()
                        + ". Please update your cart.");

                response.sendRedirect(request.getContextPath() + "/cart");
                return;
            }

            BigDecimal lineTotal = product.getPrice().multiply(
                    BigDecimal.valueOf(cartItem.getQuantity())
            );

            totalAmount = totalAmount.add(lineTotal);

            OrderItem orderItem = new OrderItem();

            orderItem.setVariantId(variant.getVariantId());
            orderItem.setQuantity(cartItem.getQuantity());
            orderItem.setPrice(product.getPrice());

            orderItems.add(orderItem);
            itemsToProcess.add(cartItem);
        }

        // Prepare order
        Order order = new Order();

        order.setUserId(userId);
        order.setTotalAmount(totalAmount);
        order.setPaymentMethod("COD");

        // Save recipient name along with the shipping address
        order.setShippingAddress(fullName + ", " + address);

        order.setShippingPhone(phone);
        order.setShippingCity(city);
        order.setShippingState(state);
        order.setShippingCountry(country);
        order.setShippingPincode(pincode);
        order.setOrderStatus("PLACED");

        // Reduce stock before saving the order
        List<CartItem> stockUpdatedItems = new ArrayList<>();

        for (CartItem cartItem : itemsToProcess) {

            boolean stockUpdated = variantDAO.decreaseStock(
                    cartItem.getVariantId(),
                    cartItem.getQuantity()
            );

            if (!stockUpdated) {

                // Restore stock already reduced
                for (CartItem updatedItem : stockUpdatedItems) {

                    variantDAO.increaseStock(
                            updatedItem.getVariantId(),
                            updatedItem.getQuantity()
                    );
                }

                setError(session,
                        "Stock changed while placing your order. Please try again.");

                response.sendRedirect(request.getContextPath() + "/cart");
                return;
            }

            stockUpdatedItems.add(cartItem);
        }

        // Save order and order items
        boolean orderPlaced = orderDAO.placeOrder(order, orderItems);

        if (!orderPlaced) {

            // Restore stock if order saving fails
            for (CartItem updatedItem : stockUpdatedItems) {

                variantDAO.increaseStock(
                        updatedItem.getVariantId(),
                        updatedItem.getQuantity()
                );
            }

            setError(session,
                    "Unable to place your order. Please try again.");

            response.sendRedirect(request.getContextPath() + "/checkout");
            return;
        }

        // Clear the user's cart after successful order placement
        cartItemDAO.clearCart(cart.getCartId());

        // Redirect to order confirmation
        response.sendRedirect(
                request.getContextPath()
                + "/order-confirmation?orderId="
                + order.getOrderId()
        );
    }

    private String getValue(HttpServletRequest request, String parameter) {

        String value = request.getParameter(parameter);

        return value == null ? "" : value.trim();
    }

    private void setError(HttpSession session, String message) {

        session.setAttribute("errorMessage", message);
    }
}
