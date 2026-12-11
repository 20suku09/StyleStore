
package com.stylestore.dao.impl;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.stylestore.dao.ProductDAO;
import com.stylestore.model.Product;
import com.stylestore.util.DBConnection;

public class ProductDAOImpl implements ProductDAO {

    // Get all active products
    @Override
    public List<Product> getAllActiveProducts() {

        List<Product> products = new ArrayList<>();

        String sql = "SELECT p.*, "
                   + "(SELECT pi.image_url FROM product_images pi "
                   + "WHERE pi.product_id = p.product_id "
                   + "AND pi.is_primary = TRUE "
                   + "ORDER BY pi.image_id LIMIT 1) AS image_url "
                   + "FROM products p "
                   + "WHERE p.is_active = TRUE "
                   + "ORDER BY p.created_at DESC";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                products.add(mapProduct(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return products;
    }

    // Get active products with pagination
    @Override
    public List<Product> getAllActiveProducts(int pageNumber, int pageSize) {

        List<Product> products = new ArrayList<>();

        String sql = "SELECT p.*, "
                   + "(SELECT pi.image_url FROM product_images pi "
                   + "WHERE pi.product_id = p.product_id "
                   + "AND pi.is_primary = TRUE "
                   + "ORDER BY pi.image_id LIMIT 1) AS image_url "
                   + "FROM products p "
                   + "WHERE p.is_active = TRUE "
                   + "ORDER BY p.created_at DESC LIMIT ? OFFSET ?";

        int offset = (pageNumber - 1) * pageSize;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, pageSize);
            ps.setInt(2, offset);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    products.add(mapProduct(rs));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return products;
    }

    // Get product using product ID
    @Override
    public Product getProductById(int productId) {

        String sql = "SELECT p.*, "
                   + "(SELECT pi.image_url FROM product_images pi "
                   + "WHERE pi.product_id = p.product_id "
                   + "AND pi.is_primary = TRUE "
                   + "ORDER BY pi.image_id LIMIT 1) AS image_url "
                   + "FROM products p "
                   + "WHERE p.product_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, productId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return mapProduct(rs);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // Get products using category ID
    @Override
    public List<Product> getProductsByCategory(int categoryId) {

        List<Product> products = new ArrayList<>();

        String sql = "SELECT p.*, "
                   + "(SELECT pi.image_url FROM product_images pi "
                   + "WHERE pi.product_id = p.product_id "
                   + "AND pi.is_primary = TRUE "
                   + "ORDER BY pi.image_id LIMIT 1) AS image_url "
                   + "FROM products p "
                   + "WHERE p.category_id = ? AND p.is_active = TRUE";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, categoryId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    products.add(mapProduct(rs));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return products;
    }

    // Search products by keyword
    @Override
    public List<Product> searchProducts(String keyword) {

        List<Product> products = new ArrayList<>();

        String sql = "SELECT p.*, "
                   + "(SELECT pi.image_url FROM product_images pi "
                   + "WHERE pi.product_id = p.product_id "
                   + "AND pi.is_primary = TRUE "
                   + "ORDER BY pi.image_id LIMIT 1) AS image_url "
                   + "FROM products p "
                   + "WHERE p.is_active = TRUE "
                   + "AND (p.product_name LIKE ? OR p.brand LIKE ? "
                   + "OR p.description LIKE ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            String searchKeyword = "%" + keyword + "%";

            ps.setString(1, searchKeyword);
            ps.setString(2, searchKeyword);
            ps.setString(3, searchKeyword);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    products.add(mapProduct(rs));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return products;
    }

    // Get products using brand
    @Override
    public List<Product> getProductsByBrand(String brand) {

        List<Product> products = new ArrayList<>();

        String sql = "SELECT p.*, "
                   + "(SELECT pi.image_url FROM product_images pi "
                   + "WHERE pi.product_id = p.product_id "
                   + "AND pi.is_primary = TRUE "
                   + "ORDER BY pi.image_id LIMIT 1) AS image_url "
                   + "FROM products p "
                   + "WHERE p.brand = ? AND p.is_active = TRUE";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, brand);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    products.add(mapProduct(rs));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return products;
    }

    // Filter products using category, brand, price range and size
    @Override
    public List<Product> filterProducts(
            Integer categoryId,
            String brand,
            BigDecimal minPrice,
            BigDecimal maxPrice,
            String size) {

        return getFilteredProducts(
                categoryId,
                brand,
                minPrice,
                maxPrice,
                size,
                null,
                "default",
                1,
                Integer.MAX_VALUE
        );
    }

    // Get filtered and sorted products with pagination
    @Override
    public List<Product> getFilteredProducts(
            Integer categoryId,
            String brand,
            BigDecimal minPrice,
            BigDecimal maxPrice,
            String size,
            String keyword,
            String sortBy,
            int pageNumber,
            int pageSize) {

        List<Product> products = new ArrayList<>();

        StringBuilder sql = new StringBuilder(
                "SELECT DISTINCT p.*, "
              + "(SELECT pi.image_url FROM product_images pi "
              + "WHERE pi.product_id = p.product_id "
              + "AND pi.is_primary = TRUE "
              + "ORDER BY pi.image_id LIMIT 1) AS image_url "
              + "FROM products p "
              + "WHERE p.is_active = TRUE "
        );

        if (size != null && !size.trim().isEmpty()) {
            sql.append(
                "AND EXISTS (SELECT 1 FROM product_variants pv "
              + "WHERE pv.product_id = p.product_id "
              + "AND pv.size = ? AND pv.stock_quantity > 0) "
            );
        }

        if (categoryId != null) {
            sql.append("AND p.category_id = ? ");
        }

        if (brand != null && !brand.trim().isEmpty()) {
            sql.append("AND p.brand = ? ");
        }

        if (minPrice != null) {
            sql.append("AND p.price >= ? ");
        }

        if (maxPrice != null) {
            sql.append("AND p.price <= ? ");
        }

        if (keyword != null && !keyword.trim().isEmpty()) {
            sql.append(
                "AND (p.product_name LIKE ? "
              + "OR p.brand LIKE ? "
              + "OR p.description LIKE ?) "
            );
        }

        sql.append(getSortClause(sortBy));

        sql.append(" LIMIT ? OFFSET ?");

        int offset = (pageNumber - 1) * pageSize;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql.toString())) {

            int index = 1;

            if (size != null && !size.trim().isEmpty()) {
                ps.setString(index++, size);
            }

            if (categoryId != null) {
                ps.setInt(index++, categoryId);
            }

            if (brand != null && !brand.trim().isEmpty()) {
                ps.setString(index++, brand);
            }

            if (minPrice != null) {
                ps.setBigDecimal(index++, minPrice);
            }

            if (maxPrice != null) {
                ps.setBigDecimal(index++, maxPrice);
            }

            if (keyword != null && !keyword.trim().isEmpty()) {
                String search = "%" + keyword.trim() + "%";

                ps.setString(index++, search);
                ps.setString(index++, search);
                ps.setString(index++, search);
            }

            ps.setInt(index++, pageSize);
            ps.setInt(index, offset);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    products.add(mapProduct(rs));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return products;
    }

    // Count products matching the applied filters
    @Override
    public int countFilteredProducts(
            Integer categoryId,
            String brand,
            BigDecimal minPrice,
            BigDecimal maxPrice,
            String size,
            String keyword) {

        StringBuilder sql = new StringBuilder(
                "SELECT COUNT(*) FROM products p "
              + "WHERE p.is_active = TRUE "
        );

        if (size != null && !size.trim().isEmpty()) {
            sql.append(
                "AND EXISTS (SELECT 1 FROM product_variants pv "
              + "WHERE pv.product_id = p.product_id "
              + "AND pv.size = ? AND pv.stock > 0) "
            );
        }

        if (categoryId != null) {
            sql.append("AND p.category_id = ? ");
        }

        if (brand != null && !brand.trim().isEmpty()) {
            sql.append("AND p.brand = ? ");
        }

        if (minPrice != null) {
            sql.append("AND p.price >= ? ");
        }

        if (maxPrice != null) {
            sql.append("AND p.price <= ? ");
        }

        if (keyword != null && !keyword.trim().isEmpty()) {
            sql.append(
                "AND (p.product_name LIKE ? "
              + "OR p.brand LIKE ? "
              + "OR p.description LIKE ?) "
            );
        }

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql.toString())) {

            int index = 1;

            if (size != null && !size.trim().isEmpty()) {
                ps.setString(index++, size);
            }

            if (categoryId != null) {
                ps.setInt(index++, categoryId);
            }

            if (brand != null && !brand.trim().isEmpty()) {
                ps.setString(index++, brand);
            }

            if (minPrice != null) {
                ps.setBigDecimal(index++, minPrice);
            }

            if (maxPrice != null) {
                ps.setBigDecimal(index++, maxPrice);
            }

            if (keyword != null && !keyword.trim().isEmpty()) {
                String search = "%" + keyword.trim() + "%";

                ps.setString(index++, search);
                ps.setString(index++, search);
                ps.setString(index++, search);
            }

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

    // Get total number of active products
    @Override
    public int getTotalActiveProducts() {

        String sql = "SELECT COUNT(*) FROM products WHERE is_active = TRUE";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return 0;
    }

    // Get all available brands
    @Override
    public List<String> getAllBrands() {

        List<String> brands = new ArrayList<>();

        String sql = "SELECT DISTINCT brand FROM products "
                   + "WHERE is_active = TRUE AND brand IS NOT NULL "
                   + "ORDER BY brand";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                brands.add(rs.getString("brand"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return brands;
    }

    // Get brands belonging to a category
    @Override
    public List<String> getBrandsByCategory(int categoryId) {

        List<String> brands = new ArrayList<>();

        String sql = "SELECT DISTINCT brand FROM products "
                   + "WHERE category_id = ? AND is_active = TRUE "
                   + "AND brand IS NOT NULL ORDER BY brand";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, categoryId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    brands.add(rs.getString("brand"));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return brands;
    }

    // Add a new product
    @Override
    public boolean addProduct(Product product) {

        String sql = "INSERT INTO products "
                   + "(category_id, product_name, description, price, brand, is_active) "
                   + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, product.getCategoryId());
            ps.setString(2, product.getProductName());
            ps.setString(3, product.getDescription());
            ps.setBigDecimal(4, product.getPrice());
            ps.setString(5, product.getBrand());
            ps.setBoolean(6, product.isActive());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Update product details
    @Override
    public boolean updateProduct(Product product) {

        String sql = "UPDATE products SET category_id = ?, "
                   + "product_name = ?, description = ?, price = ?, "
                   + "brand = ?, is_active = ? "
                   + "WHERE product_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, product.getCategoryId());
            ps.setString(2, product.getProductName());
            ps.setString(3, product.getDescription());
            ps.setBigDecimal(4, product.getPrice());
            ps.setString(5, product.getBrand());
            ps.setBoolean(6, product.isActive());
            ps.setInt(7, product.getProductId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Deactivate a product
    @Override
    public boolean deactivateProduct(int productId) {

        String sql = "UPDATE products SET is_active = FALSE "
                   + "WHERE product_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, productId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Activate a product
    @Override
    public boolean activateProduct(int productId) {

        String sql = "UPDATE products SET is_active = TRUE "
                   + "WHERE product_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, productId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Validate sorting option and return SQL clause
    private String getSortClause(String sortBy) {

        if (sortBy == null) {
            return "ORDER BY p.created_at DESC";
        }

        switch (sortBy) {

            case "price_low_to_high":
                return "ORDER BY p.price ASC";

            case "price_high_to_low":
                return "ORDER BY p.price DESC";

            case "newest":
                return "ORDER BY p.created_at DESC";

            case "default":
            default:
                return "ORDER BY p.created_at DESC";
        }
    }

    // Convert ResultSet row into Product object
    private Product mapProduct(ResultSet rs) throws SQLException {

        Product product = new Product();

        product.setProductId(rs.getInt("product_id"));
        product.setCategoryId(rs.getInt("category_id"));
        product.setProductName(rs.getString("product_name"));
        product.setDescription(rs.getString("description"));
        product.setPrice(rs.getBigDecimal("price"));
        product.setBrand(rs.getString("brand"));
        product.setActive(rs.getBoolean("is_active"));
        product.setCreatedAt(rs.getTimestamp("created_at"));
        product.setImageUrl(rs.getString("image_url"));

        return product;
    }
}
