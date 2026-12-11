

package com.stylestore.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.stylestore.dao.CategoryDAO;
import com.stylestore.model.Category;
import com.stylestore.util.DBConnection;

public class CategoryDAOImpl implements CategoryDAO {

    // Get all categories
    @Override
    public List<Category> getAllCategories() {

        List<Category> categories = new ArrayList<>();

        String sql = "SELECT * FROM categories ORDER BY category_name";

        try (Connection connection = DBConnection.getConnection()) {

            if (connection == null) {
                return categories;
            }

            try (PreparedStatement ps = connection.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    categories.add(mapCategory(rs));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return categories;
    }

    // Get category using category ID
    @Override
    public Category getCategoryById(int categoryId) {

        String sql = "SELECT * FROM categories WHERE category_id = ?";

        try (Connection connection = DBConnection.getConnection()) {

            if (connection == null) {
                return null;
            }

            try (PreparedStatement ps = connection.prepareStatement(sql)) {

                ps.setInt(1, categoryId);

                try (ResultSet rs = ps.executeQuery()) {

                    if (rs.next()) {
                        return mapCategory(rs);
                    }
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // Get category using category name
    @Override
    public Category getCategoryByName(String categoryName) {

        String sql = "SELECT * FROM categories WHERE category_name = ?";

        try (Connection connection = DBConnection.getConnection()) {

            if (connection == null) {
                return null;
            }

            try (PreparedStatement ps = connection.prepareStatement(sql)) {

                ps.setString(1, categoryName);

                try (ResultSet rs = ps.executeQuery()) {

                    if (rs.next()) {
                        return mapCategory(rs);
                    }
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // Convert ResultSet row into Category object
    private Category mapCategory(ResultSet rs) throws SQLException {

        Category category = new Category();

        category.setCategoryId(rs.getInt("category_id"));
        category.setCategoryName(rs.getString("category_name"));
        category.setDescription(rs.getString("description"));

        return category;
    }
}
