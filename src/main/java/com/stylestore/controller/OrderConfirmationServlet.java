
package com.stylestore.controller;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import com.stylestore.dao.OrderDAO;
import com.stylestore.dao.impl.OrderDAOImpl;
import com.stylestore.model.Order;

@WebServlet("/order-confirmation")
public class OrderConfirmationServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private OrderDAO orderDAO;

    @Override
    public void init() {
        orderDAO = new OrderDAOImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("userId") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        int userId = (Integer) session.getAttribute("userId");

        String orderIdParameter = request.getParameter("orderId");

        if (orderIdParameter == null || orderIdParameter.trim().isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/home");
            return;
        }

        try {
            int orderId = Integer.parseInt(orderIdParameter);

            Order order = orderDAO.getOrderById(orderId);

            if (order == null || order.getUserId() != userId) {
                response.sendRedirect(request.getContextPath() + "/home");
                return;
            }

            request.setAttribute("order", order);

            request.getRequestDispatcher(
                    "/WEB-INF/views/order-confirmation.jsp"
            ).forward(request, response);

        } catch (NumberFormatException e) {
            response.sendRedirect(request.getContextPath() + "/home");
        }
    }
}
