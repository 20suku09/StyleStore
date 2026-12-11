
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

import com.stylestore.dao.OrderDAO;
import com.stylestore.dao.OrderItemDAO;
import com.stylestore.dao.ProductDAO;
import com.stylestore.dao.ProductVariantDAO;

import com.stylestore.dao.impl.OrderDAOImpl;
import com.stylestore.dao.impl.OrderItemDAOImpl;
import com.stylestore.dao.impl.ProductDAOImpl;
import com.stylestore.dao.impl.ProductVariantDAOImpl;

import com.stylestore.model.Order;
import com.stylestore.model.OrderItem;
import com.stylestore.model.Product;
import com.stylestore.model.ProductVariant;

@WebServlet("/order-details")
public class OrderDetailsServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private OrderDAO orderDAO;
    private OrderItemDAO orderItemDAO;
    private ProductDAO productDAO;
    private ProductVariantDAO variantDAO;

    @Override
    public void init() {

        orderDAO = new OrderDAOImpl();
        orderItemDAO = new OrderItemDAOImpl();
        productDAO = new ProductDAOImpl();
        variantDAO = new ProductVariantDAOImpl();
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

        String orderIdParameter = request.getParameter("orderId");

        // Check order ID
        if (orderIdParameter == null || orderIdParameter.trim().isEmpty()) {

            response.sendRedirect(
                    request.getContextPath() + "/my-orders"
            );
            return;
        }

        try {

            int orderId = Integer.parseInt(orderIdParameter);

            // Get order belonging to the logged-in user
            Order order = orderDAO.getOrderByIdAndUserId(
                    orderId, userId
            );

            if (order == null) {

                response.sendRedirect(
                        request.getContextPath() + "/my-orders"
                );
                return;
            }

            // Get all items belonging to this order
            List<OrderItem> orderItems =
                    orderItemDAO.getOrderItemsByOrderId(orderId);

            List<Map<String, Object>> orderDetails =
                    new ArrayList<>();

            for (OrderItem item : orderItems) {

                ProductVariant variant =
                        variantDAO.getVariantById(item.getVariantId());

                if (variant == null) {
                    continue;
                }

                Product product =
                        productDAO.getProductById(variant.getProductId());

                if (product == null) {
                    continue;
                }

                BigDecimal lineTotal = item.getPrice().multiply(
                        BigDecimal.valueOf(item.getQuantity())
                );

                Map<String, Object> itemDetails = new HashMap<>();

                itemDetails.put("orderItem", item);
                itemDetails.put("variant", variant);
                itemDetails.put("product", product);
                itemDetails.put("lineTotal", lineTotal);

                orderDetails.add(itemDetails);
            }

            request.setAttribute("order", order);
            request.setAttribute("orderDetails", orderDetails);

            request.getRequestDispatcher(
                    "/WEB-INF/views/order-details.jsp"
            ).forward(request, response);

        } catch (NumberFormatException e) {

            response.sendRedirect(
                    request.getContextPath() + "/my-orders"
            );
        }
    }
}
