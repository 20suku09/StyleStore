
package com.stylestore.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.stylestore.dao.ProductVariantDAO;
import com.stylestore.model.ProductVariant;
import com.stylestore.util.DBConnection;

public class ProductVariantDAOImpl implements ProductVariantDAO {

    // Convert ResultSet data into ProductVariant object
    private ProductVariant mapProductVariant(ResultSet rs) throws SQLException {

        ProductVariant variant = new ProductVariant();

        variant.setVariantId(rs.getInt("variant_id"));
        variant.setProductId(rs.getInt("product_id"));
        variant.setSize(rs.getString("size"));
        variant.setStock(rs.getInt("stock_quantity"));

        return variant;
    }

    // Get all variants of a particular product
    @Override
    public List<ProductVariant> getVariantsByProductId(int productId) {

        List<ProductVariant> variants = new ArrayList<>();

        String sql = "SELECT * FROM product_variants WHERE product_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, productId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    variants.add(mapProductVariant(rs));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return variants;
    }

    // Get variant using variant ID
    @Override
    public ProductVariant getVariantById(int variantId) {

        String sql = "SELECT * FROM product_variants WHERE variant_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, variantId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return mapProductVariant(rs);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // Get variant using product ID and size
    @Override
    public ProductVariant getVariantByProductAndSize(int productId, String size) {

        String sql = "SELECT * FROM product_variants "
                   + "WHERE product_id = ? AND size = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, productId);
            ps.setString(2, size);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return mapProductVariant(rs);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // Get available sizes of a product
    @Override
    public List<String> getAvailableSizes(int productId) {

        List<String> sizes = new ArrayList<>();

        String sql = "SELECT size FROM product_variants "
                   + "WHERE product_id = ? AND stock_quantity > 0";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, productId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    sizes.add(rs.getString("size"));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return sizes;
    }

    // Check whether sufficient stock is available
    @Override
    public boolean isStockAvailable(int variantId, int quantity) {

        String sql = "SELECT stock_quantity FROM product_variants "
                   + "WHERE variant_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, variantId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return rs.getInt("stock_quantity") >= quantity;
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Get available stock quantity
    @Override
    public int getStockQuantity(int variantId) {

        String sql = "SELECT stock_quantity FROM product_variants "
                   + "WHERE variant_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, variantId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return rs.getInt("stock_quantity");
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return -1;
    }

    // Add a new product variant
    @Override
    public boolean addVariant(ProductVariant variant) {

        String sql = "INSERT INTO product_variants "
                   + "(product_id, size, stock_quantity) "
                   + "VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, variant.getProductId());
            ps.setString(2, variant.getSize());
            ps.setInt(3, variant.getStock());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Update an existing product variant
    @Override
    public boolean updateVariant(ProductVariant variant) {

        String sql = "UPDATE product_variants "
                   + "SET size = ?, stock_quantity = ? "
                   + "WHERE variant_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, variant.getSize());
            ps.setInt(2, variant.getStock());
            ps.setInt(3, variant.getVariantId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Set stock to a particular quantity
    @Override
    public boolean updateStock(int variantId, int quantity) {

        String sql = "UPDATE product_variants "
                   + "SET stock_quantity = ? WHERE variant_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, quantity);
            ps.setInt(2, variantId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Increase stock quantity
    @Override
    public boolean increaseStock(int variantId, int quantity) {

        String sql = "UPDATE product_variants "
                   + "SET stock_quantity = stock_quantity + ? "
                   + "WHERE variant_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, quantity);
            ps.setInt(2, variantId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Decrease stock quantity only when sufficient stock exists
    @Override
    public boolean decreaseStock(int variantId, int quantity) {

        String sql = "UPDATE product_variants "
                   + "SET stock_quantity = stock_quantity - ? "
                   + "WHERE variant_id = ? AND stock_quantity >= ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, quantity);
            ps.setInt(2, variantId);
            ps.setInt(3, quantity);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Delete a particular variant
    @Override
    public boolean deleteVariant(int variantId) {

        String sql = "DELETE FROM product_variants WHERE variant_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, variantId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }
}
