
package com.stylestore.controller;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import com.stylestore.dao.CartDAO;
import com.stylestore.dao.CartItemDAO;
import com.stylestore.dao.ProductDAO;
import com.stylestore.dao.ProductVariantDAO;
import com.stylestore.dao.UserDAO;

import com.stylestore.dao.impl.CartDAOImpl;
import com.stylestore.dao.impl.CartItemDAOImpl;
import com.stylestore.dao.impl.ProductDAOImpl;
import com.stylestore.dao.impl.ProductVariantDAOImpl;
import com.stylestore.dao.impl.UserDAOImpl;

import com.stylestore.model.Cart;
import com.stylestore.model.CartItem;
import com.stylestore.model.Product;
import com.stylestore.model.ProductVariant;
import com.stylestore.model.User;

@WebServlet("/checkout")
public class CheckoutServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private CartDAO cartDAO;
    private CartItemDAO cartItemDAO;
    private ProductDAO productDAO;
    private ProductVariantDAO variantDAO;
    private UserDAO userDAO;

    @Override
    public void init() throws ServletException {

        cartDAO = new CartDAOImpl();
        cartItemDAO = new CartItemDAOImpl();
        productDAO = new ProductDAOImpl();
        variantDAO = new ProductVariantDAOImpl();
        userDAO = new UserDAOImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request,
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

        // Retrieve logged-in user
        User user = userDAO.getUserById(userId);

        if (user == null) {
            session.invalidate();
            response.sendRedirect(
                request.getContextPath() + "/login"
            );
            return;
        }

        // Retrieve user's cart
        Cart cart = cartDAO.getCartByUserId(userId);

        if (cart == null) {
            response.sendRedirect(
                request.getContextPath() + "/cart"
            );
            return;
        }

        // Retrieve cart items
        List<CartItem> cartItems =
                cartItemDAO.getCartItems(cart.getCartId());

        if (cartItems == null || cartItems.isEmpty()) {
            response.sendRedirect(
                request.getContextPath() + "/cart"
            );
            return;
        }

        List<Map<String, Object>> checkoutItems =
                new ArrayList<>();

        BigDecimal subtotal = BigDecimal.ZERO;

        // Retrieve product and variant details
        for (CartItem cartItem : cartItems) {

            ProductVariant variant =
                    variantDAO.getVariantById(
                        cartItem.getVariantId()
                    );

            if (variant == null) {
                continue;
            }

            Product product =
                    productDAO.getProductById(
                        variant.getProductId()
                    );

            if (product == null || !product.isActive()) {
                continue;
            }

            BigDecimal lineTotal =
                    product.getPrice().multiply(
                        BigDecimal.valueOf(cartItem.getQuantity())
                    );

            Map<String, Object> item = new HashMap<>();

            item.put("cartItem", cartItem);
            item.put("variant", variant);
            item.put("product", product);
            item.put("lineTotal", lineTotal);

            checkoutItems.add(item);

            subtotal = subtotal.add(lineTotal);
        }

        if (checkoutItems.isEmpty()) {
            response.sendRedirect(
                request.getContextPath() + "/cart"
            );
            return;
        }

        // Send data to checkout.jsp
        request.setAttribute("user", user);
        request.setAttribute("checkoutItems", checkoutItems);
        request.setAttribute("subtotal", subtotal);
        request.setAttribute("cartItemCount", checkoutItems.size());

        request.getRequestDispatcher(
            "/WEB-INF/views/checkout.jsp"
        ).forward(request, response);
    }
}
