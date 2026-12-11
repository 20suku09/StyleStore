
package com.stylestore.controller;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.stylestore.dao.CartDAO;
import com.stylestore.dao.CartItemDAO;
import com.stylestore.dao.ProductDAO;
import com.stylestore.dao.ProductVariantDAO;

import com.stylestore.dao.impl.CartDAOImpl;
import com.stylestore.dao.impl.CartItemDAOImpl;
import com.stylestore.dao.impl.ProductDAOImpl;
import com.stylestore.dao.impl.ProductVariantDAOImpl;

import com.stylestore.model.Cart;
import com.stylestore.model.CartItem;
import com.stylestore.model.Product;
import com.stylestore.model.ProductVariant;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/cart")
public class CartServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private CartDAO cartDAO;
    private CartItemDAO cartItemDAO;
    private ProductDAO productDAO;
    private ProductVariantDAO productVariantDAO;

    @Override
    public void init() throws ServletException {

        cartDAO = new CartDAOImpl();
        cartItemDAO = new CartItemDAOImpl();
        productDAO = new ProductDAOImpl();
        productVariantDAO = new ProductVariantDAOImpl();
    }

    // Display cart
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("userId") == null) {
            response.sendRedirect(
                request.getContextPath() + "/login"
            );
            return;
        }

        int userId = (Integer) session.getAttribute("userId");

        Cart cart = cartDAO.getOrCreateCart(userId);

        if (cart == null) {
            throw new ServletException("Unable to retrieve or create cart.");
        }

        List<CartItem> cartItems =
                cartItemDAO.getCartItems(cart.getCartId());

        List<Map<String, Object>> displayItems = new ArrayList<>();

        BigDecimal subtotal = BigDecimal.ZERO;

        for (CartItem cartItem : cartItems) {

            ProductVariant variant =
                    productVariantDAO.getVariantById(
                        cartItem.getVariantId()
                    );

            if (variant == null) {
                continue;
            }

            Product product =
                    productDAO.getProductById(
                        variant.getProductId()
                    );

            if (product == null) {
                continue;
            }

            BigDecimal lineTotal = product.getPrice().multiply(
                BigDecimal.valueOf(cartItem.getQuantity())
            );

            Map<String, Object> item = new HashMap<>();

            item.put("cartItem", cartItem);
            item.put("variant", variant);
            item.put("product", product);
            item.put("lineTotal", lineTotal);

            displayItems.add(item);

            subtotal = subtotal.add(lineTotal);
        }

        request.setAttribute("cartItems", displayItems);
        request.setAttribute("subtotal", subtotal);
        request.setAttribute(
            "cartItemCount",
            cartItemDAO.getCartItemCount(cart.getCartId())
        );

        request.setAttribute("cartId", cart.getCartId());

        // Retrieve success/error messages
        request.setAttribute(
            "cartMessage",
            session.getAttribute("cartMessage")
        );

        request.setAttribute(
            "cartError",
            session.getAttribute("cartError")
        );

        session.removeAttribute("cartMessage");
        session.removeAttribute("cartError");

        request.getRequestDispatcher(
            "/WEB-INF/views/cart.jsp"
        ).forward(request, response);
    }

    // Handle all cart operations
    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("userId") == null) {
            response.sendRedirect(
                request.getContextPath() + "/login"
            );
            return;
        }

        int userId = (Integer) session.getAttribute("userId");

        String action = request.getParameter("action");

        if (action == null || action.trim().isEmpty()) {
            setError(session, "Invalid cart operation.");
            redirectToCart(request, response);
            return;
        }

        Cart cart = cartDAO.getOrCreateCart(userId);

        if (cart == null) {
            setError(session, "Unable to access your cart.");
            redirectToCart(request, response);
            return;
        }

        switch (action) {

            case "add":
                addToCart(request, session, cart);
                break;

            case "update":
                updateCart(request, session, cart);
                break;

            case "remove":
                removeFromCart(request, session, cart);
                break;

            case "clear":
                clearCart(session, cart);
                break;

            default:
                setError(session, "Invalid cart operation.");
                break;
        }

        redirectToCart(request, response);
    }

    // Add product to cart
    private void addToCart(HttpServletRequest request,
                           HttpSession session,
                           Cart cart) {

        Integer variantId = parsePositiveInteger(
            request.getParameter("variantId")
        );

        Integer quantity = parsePositiveInteger(
            request.getParameter("quantity")
        );

        if (variantId == null || quantity == null) {
            setError(session, "Please select a valid size and quantity.");
            return;
        }

        ProductVariant variant =
                productVariantDAO.getVariantById(variantId);

        if (variant == null) {
            setError(session, "Selected product size does not exist.");
            return;
        }

        Product product =
                productDAO.getProductById(variant.getProductId());

        if (product == null || !product.isActive()) {
            setError(session, "This product is currently unavailable.");
            return;
        }

        CartItem existingItem =
                cartItemDAO.getCartItemByCartAndVariant(
                    cart.getCartId(),
                    variantId
                );

        int newQuantity = quantity;

        if (existingItem != null) {
            newQuantity += existingItem.getQuantity();
        }

        if (!productVariantDAO.isStockAvailable(
                variantId, newQuantity)) {

            setError(
                session,
                "Insufficient stock. Available quantity: "
                + productVariantDAO.getStockQuantity(variantId)
            );
            return;
        }

        boolean success;

        if (existingItem != null) {

            success = cartItemDAO.updateCartItemQuantity(
                existingItem.getCartItemId(),
                newQuantity
            );

        } else {

            CartItem cartItem = new CartItem();

            cartItem.setCartId(cart.getCartId());
            cartItem.setVariantId(variantId);
            cartItem.setQuantity(quantity);

            success = cartItemDAO.addCartItem(cartItem);
        }

        if (success) {
            setMessage(session, "Product added to your cart successfully.");
        } else {
            setError(session, "Unable to add product to cart.");
        }
    }

    // Update cart item quantity
    private void updateCart(HttpServletRequest request,
                            HttpSession session,
                            Cart cart) {

        Integer cartItemId = parsePositiveInteger(
            request.getParameter("cartItemId")
        );

        Integer quantity = parsePositiveInteger(
            request.getParameter("quantity")
        );

        if (cartItemId == null || quantity == null) {
            setError(session, "Invalid cart item or quantity.");
            return;
        }

        CartItem cartItem =
                cartItemDAO.getCartItemById(cartItemId);

        if (cartItem == null
                || cartItem.getCartId() != cart.getCartId()) {

            setError(session, "Cart item not found.");
            return;
        }

        ProductVariant variant =
                productVariantDAO.getVariantById(
                    cartItem.getVariantId()
                );

        if (variant == null) {
            setError(session, "Selected product size is unavailable.");
            return;
        }

        Product product =
                productDAO.getProductById(variant.getProductId());

        if (product == null || !product.isActive()) {
            setError(session, "This product is currently unavailable.");
            return;
        }

        if (!productVariantDAO.isStockAvailable(
                cartItem.getVariantId(), quantity)) {

            setError(
                session,
                "Insufficient stock. Available quantity: "
                + productVariantDAO.getStockQuantity(
                    cartItem.getVariantId()
                )
            );
            return;
        }

        boolean updated = cartItemDAO.updateCartItemQuantity(
            cartItemId,
            quantity
        );

        if (updated) {
            setMessage(session, "Cart quantity updated successfully.");
        } else {
            setError(session, "Unable to update cart quantity.");
        }
    }

    // Remove an item from cart
    private void removeFromCart(HttpServletRequest request,
                                HttpSession session,
                                Cart cart) {

        Integer cartItemId = parsePositiveInteger(
            request.getParameter("cartItemId")
        );

        if (cartItemId == null) {
            setError(session, "Invalid cart item.");
            return;
        }

        CartItem cartItem =
                cartItemDAO.getCartItemById(cartItemId);

        if (cartItem == null
                || cartItem.getCartId() != cart.getCartId()) {

            setError(session, "Cart item not found.");
            return;
        }

        boolean removed =
                cartItemDAO.removeCartItem(cartItemId);

        if (removed) {
            setMessage(session, "Product removed from your cart.");
        } else {
            setError(session, "Unable to remove product.");
        }
    }

    // Clear all items from cart
    private void clearCart(HttpSession session, Cart cart) {

        boolean cleared =
                cartItemDAO.clearCart(cart.getCartId());

        if (cleared) {
            setMessage(session, "Your cart has been cleared.");
        } else {
            setError(session, "Unable to clear your cart.");
        }
    }

    // Convert request parameter into a positive integer
    private Integer parsePositiveInteger(String value) {

        try {

            int number = Integer.parseInt(value);

            if (number > 0) {
                return number;
            }

        } catch (NumberFormatException | NullPointerException e) {
            return null;
        }

        return null;
    }

    private void setMessage(HttpSession session, String message) {
        session.setAttribute("cartMessage", message);
        session.removeAttribute("cartError");
    }

    private void setError(HttpSession session, String message) {
        session.setAttribute("cartError", message);
        session.removeAttribute("cartMessage");
    }

    private void redirectToCart(HttpServletRequest request,
                                HttpServletResponse response)
                                throws IOException {

        response.sendRedirect(
            request.getContextPath() + "/cart"
        );
    }
}
