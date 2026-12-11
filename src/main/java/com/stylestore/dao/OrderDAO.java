

package com.stylestore.dao;

import java.util.List;

import com.stylestore.model.Order;
import com.stylestore.model.OrderItem;

public interface OrderDAO {

    // Place an order along with its order items
    boolean placeOrder(Order order, List<OrderItem> orderItems);

    // Get order using order ID
    Order getOrderById(int orderId);

    // Get order using order ID and user ID
    Order getOrderByIdAndUserId(
            int orderId,
            int userId
    );

    // Get all orders belonging to a user
    List<Order> getOrdersByUserId(int userId);

    // Get orders belonging to a user with pagination
    List<Order> getOrdersByUserId(
            int userId,
            int pageNumber,
            int pageSize
    );

    // Count total orders belonging to a user
    int countOrdersByUserId(int userId);

    // Update order status
    boolean updateOrderStatus(
            int orderId,
            String orderStatus
    );

    // Cancel an order belonging to a user
    boolean cancelOrder(int orderId, int userId);

}
