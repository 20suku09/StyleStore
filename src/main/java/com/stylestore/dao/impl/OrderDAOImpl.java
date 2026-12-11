
package com.stylestore.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.stylestore.dao.OrderDAO;
import com.stylestore.model.Order;
import com.stylestore.model.OrderItem;
import com.stylestore.util.DBConnection;

public class OrderDAOImpl implements OrderDAO {

    // Place an order and save all its order items
    @Override
    public boolean placeOrder(Order order, List<OrderItem> orderItems) {

        String orderSql = "INSERT INTO orders "
                + "(user_id, total_amount, payment_method, "
                + "shipping_address, shipping_phone, shipping_city, "
                + "shipping_state, shipping_country, shipping_pincode, "
                + "order_status) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        String orderItemSql = "INSERT INTO order_items "
                + "(order_id, variant_id, quantity, price) "
                + "VALUES (?, ?, ?, ?)";

        if (order == null || orderItems == null || orderItems.isEmpty()) {
            return false;
        }

        try (Connection connection = DBConnection.getConnection()) {

            if (connection == null) {
                return false;
            }

            try {
                connection.setAutoCommit(false);

                int generatedOrderId;

                // Insert order
                try (PreparedStatement ps = connection.prepareStatement(
                        orderSql, Statement.RETURN_GENERATED_KEYS)) {

                    ps.setInt(1, order.getUserId());
                    ps.setBigDecimal(2, order.getTotalAmount());
                    ps.setString(3, order.getPaymentMethod());
                    ps.setString(4, order.getShippingAddress());
                    ps.setString(5, order.getShippingPhone());
                    ps.setString(6, order.getShippingCity());
                    ps.setString(7, order.getShippingState());
                    ps.setString(8, order.getShippingCountry());
                    ps.setString(9, order.getShippingPincode());
                    ps.setString(10, order.getOrderStatus());

                    int affectedRows = ps.executeUpdate();

                    if (affectedRows == 0) {
                        connection.rollback();
                        return false;
                    }

                    try (ResultSet keys = ps.getGeneratedKeys()) {

                        if (keys.next()) {
                            generatedOrderId = keys.getInt(1);
                        } else {
                            connection.rollback();
                            return false;
                        }
                    }
                }

                // Insert all order items
                try (PreparedStatement ps =
                        connection.prepareStatement(orderItemSql)) {

                    for (OrderItem item : orderItems) {

                        ps.setInt(1, generatedOrderId);
                        ps.setInt(2, item.getVariantId());
                        ps.setInt(3, item.getQuantity());
                        ps.setBigDecimal(4, item.getPrice());

                        ps.addBatch();
                    }

                    ps.executeBatch();
                }

                connection.commit();

                order.setOrderId(generatedOrderId);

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

    // Get order using order ID
    @Override
    public Order getOrderById(int orderId) {

        String sql = "SELECT * FROM orders WHERE order_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, orderId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return mapOrder(rs);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // Get an order only if it belongs to the given user
    @Override
    public Order getOrderByIdAndUserId(int orderId, int userId) {

        String sql = "SELECT * FROM orders "
                   + "WHERE order_id = ? AND user_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, orderId);
            ps.setInt(2, userId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return mapOrder(rs);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // Get all orders placed by a user
    @Override
    public List<Order> getOrdersByUserId(int userId) {

        List<Order> orders = new ArrayList<>();

        String sql = "SELECT * FROM orders "
                   + "WHERE user_id = ? ORDER BY order_date DESC";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    orders.add(mapOrder(rs));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return orders;
    }

    // Get a user's orders with pagination
    @Override
    public List<Order> getOrdersByUserId(
            int userId, int pageNumber, int pageSize) {

        List<Order> orders = new ArrayList<>();

        String sql = "SELECT * FROM orders "
                   + "WHERE user_id = ? "
                   + "ORDER BY order_date DESC LIMIT ? OFFSET ?";

        int offset = (pageNumber - 1) * pageSize;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setInt(2, pageSize);
            ps.setInt(3, offset);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    orders.add(mapOrder(rs));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return orders;
    }

    // Count orders belonging to a user
    @Override
    public int countOrdersByUserId(int userId) {

        String sql = "SELECT COUNT(*) FROM orders WHERE user_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return rs.getInt(1);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return 0;
    }

    // Update order status
    @Override
    public boolean updateOrderStatus(int orderId, String orderStatus) {

        String sql = "UPDATE orders SET order_status = ? "
                   + "WHERE order_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, orderStatus);
            ps.setInt(2, orderId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Cancel an order belonging to a particular user
    @Override
    public boolean cancelOrder(int orderId, int userId) {

        String sql = "UPDATE orders SET order_status = 'CANCELLED' "
                   + "WHERE order_id = ? AND user_id = ? "
                   + "AND order_status IN ('PENDING', 'CONFIRMED')";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, orderId);
            ps.setInt(2, userId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Convert ResultSet row into Order object
    private Order mapOrder(ResultSet rs) throws SQLException {

        Order order = new Order();

        order.setOrderId(rs.getInt("order_id"));
        order.setUserId(rs.getInt("user_id"));
        order.setTotalAmount(rs.getBigDecimal("total_amount"));

        order.setPaymentMethod(rs.getString("payment_method"));

        order.setShippingAddress(rs.getString("shipping_address"));
        order.setShippingPhone(rs.getString("shipping_phone"));
        order.setShippingCity(rs.getString("shipping_city"));
        order.setShippingState(rs.getString("shipping_state"));
        order.setShippingCountry(rs.getString("shipping_country"));
        order.setShippingPincode(rs.getString("shipping_pincode"));

        order.setOrderStatus(rs.getString("order_status"));
        order.setOrderDate(rs.getTimestamp("order_date"));

        return order;
    }
}
