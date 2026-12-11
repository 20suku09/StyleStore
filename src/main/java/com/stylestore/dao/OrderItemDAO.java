

package com.stylestore.dao;

import java.util.List;

import com.stylestore.model.OrderItem;

public interface OrderItemDAO {

    // Get all items belonging to an order
    List<OrderItem> getOrderItemsByOrderId(int orderId);

    // Get an order item using its ID
    OrderItem getOrderItemById(int orderItemId);

    // Add a single order item
    boolean addOrderItem(OrderItem orderItem);

    // Add multiple order items
    boolean addOrderItems(List<OrderItem> orderItems);

    // Delete all items belonging to an order
    boolean deleteOrderItemsByOrderId(int orderId);

}
