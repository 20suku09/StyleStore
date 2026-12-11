
package com.stylestore.controller;

import java.io.IOException;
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

@WebServlet("/my-orders")
public class MyOrdersServlet extends HttpServlet {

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

        // Check whether the customer is logged in
        if (session == null || session.getAttribute("userId") == null) {

            response.sendRedirect(
                    request.getContextPath() + "/login"
            );
            return;
        }

        int userId = (Integer) session.getAttribute("userId");

        // Retrieve orders belonging to this customer
        List<Order> orders = orderDAO.getOrdersByUserId(userId);

        // Store products for each order
        Map<Integer, List<Map<String, Object>>> orderProducts =
                new HashMap<>();

        for (Order order : orders) {

            List<OrderItem> orderItems =
                    orderItemDAO.getOrderItemsByOrderId(
                            order.getOrderId()
                    );

            List<Map<String, Object>> products =
                    new ArrayList<>();

            for (OrderItem item : orderItems) {

                ProductVariant variant =
                        variantDAO.getVariantById(item.getVariantId());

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

                Map<String, Object> productDetails =
                        new HashMap<>();

                productDetails.put("product", product);
                productDetails.put("variant", variant);
                productDetails.put("orderItem", item);

                products.add(productDetails);
            }

            orderProducts.put(order.getOrderId(), products);
        }

        request.setAttribute("orders", orders);
        request.setAttribute("orderProducts", orderProducts);

        request.getRequestDispatcher(
                "/WEB-INF/views/my-orders.jsp"
        ).forward(request, response);
    }
}
