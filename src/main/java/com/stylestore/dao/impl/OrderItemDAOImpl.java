
package com.stylestore.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.stylestore.dao.OrderItemDAO;
import com.stylestore.model.OrderItem;
import com.stylestore.util.DBConnection;

public class OrderItemDAOImpl implements OrderItemDAO {

    // Get all items belonging to a particular order
    @Override
    public List<OrderItem> getOrderItemsByOrderId(int orderId) {

        List<OrderItem> orderItems = new ArrayList<>();

        String sql = "SELECT * FROM order_items WHERE order_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, orderId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    orderItems.add(mapOrderItem(rs));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return orderItems;
    }

    // Get a particular order item using its ID
    @Override
    public OrderItem getOrderItemById(int orderItemId) {

        String sql = "SELECT * FROM order_items "
                   + "WHERE order_item_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, orderItemId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return mapOrderItem(rs);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // Add a single item to an order
    @Override
    public boolean addOrderItem(OrderItem orderItem) {

        if (orderItem.getQuantity() <= 0) {
            return false;
        }

        String sql = "INSERT INTO order_items "
                   + "(order_id, variant_id, quantity, price) "
                   + "VALUES (?, ?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, orderItem.getOrderId());
            ps.setInt(2, orderItem.getVariantId());
            ps.setInt(3, orderItem.getQuantity());
            ps.setBigDecimal(4, orderItem.getPrice());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Add multiple items to an order
    @Override
    public boolean addOrderItems(List<OrderItem> orderItems) {

        if (orderItems == null || orderItems.isEmpty()) {
            return false;
        }

        String sql = "INSERT INTO order_items "
                   + "(order_id, variant_id, quantity, price) "
                   + "VALUES (?, ?, ?, ?)";

        try (Connection connection = DBConnection.getConnection()) {

            if (connection == null) {
                return false;
            }

            try {
                connection.setAutoCommit(false);

                try (PreparedStatement ps = connection.prepareStatement(sql)) {

                    for (OrderItem item : orderItems) {

                        if (item.getQuantity() <= 0) {
                            connection.rollback();
                            return false;
                        }

                        ps.setInt(1, item.getOrderId());
                        ps.setInt(2, item.getVariantId());
                        ps.setInt(3, item.getQuantity());
                        ps.setBigDecimal(4, item.getPrice());

                        ps.addBatch();
                    }

                    ps.executeBatch();
                }

                connection.commit();
                return true;

            } catch (SQLException e) {

                connection.rollback();
                e.printStackTrace();
                return false;

            } finally {
                connection.setAutoCommit(true);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Delete all items belonging to an order
    @Override
    public boolean deleteOrderItemsByOrderId(int orderId) {

        String sql = "DELETE FROM order_items WHERE order_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, orderId);

            return ps.executeUpdate() >= 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Convert ResultSet row into OrderItem object
    private OrderItem mapOrderItem(ResultSet rs) throws SQLException {

        OrderItem orderItem = new OrderItem();

        orderItem.setOrderItemId(rs.getInt("order_item_id"));
        orderItem.setOrderId(rs.getInt("order_id"));
        orderItem.setVariantId(rs.getInt("variant_id"));
        orderItem.setQuantity(rs.getInt("quantity"));
        orderItem.setPrice(rs.getBigDecimal("price"));

        return orderItem;
    }
}
