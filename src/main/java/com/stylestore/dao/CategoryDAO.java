
package com.stylestore.dao;

import java.util.List;

import com.stylestore.model.Category;

public interface CategoryDAO {

    // Get all categories
    List<Category> getAllCategories();

    // Get category using category ID
    Category getCategoryById(int categoryId);

    // Get category using category name
    Category getCategoryByName(String categoryName);

}
