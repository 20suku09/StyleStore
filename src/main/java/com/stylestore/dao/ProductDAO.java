
package com.stylestore.dao;

import java.math.BigDecimal;
import java.util.List;

import com.stylestore.model.Product;

public interface ProductDAO {

    // Get all active products
    List<Product> getAllActiveProducts();

    // Get active products with pagination
    List<Product> getAllActiveProducts(int pageNumber, int pageSize);

    // Get product using product ID
    Product getProductById(int productId);

    // Get products using category ID
    List<Product> getProductsByCategory(int categoryId);

    // Search products by keyword
    List<Product> searchProducts(String keyword);

    // Get products using brand
    List<Product> getProductsByBrand(String brand);

    // Filter products using category, brand, price range and size
    List<Product> filterProducts(
            Integer categoryId,
            String brand,
            BigDecimal minPrice,
            BigDecimal maxPrice,
            String size
    );

    // Get filtered and sorted products with pagination
    List<Product> getFilteredProducts(
            Integer categoryId,
            String brand,
            BigDecimal minPrice,
            BigDecimal maxPrice,
            String size,
            String keyword,
            String sortBy,
            int pageNumber,
            int pageSize
    );

    // Count products matching the applied filters
    int countFilteredProducts(
            Integer categoryId,
            String brand,
            BigDecimal minPrice,
            BigDecimal maxPrice,
            String size,
            String keyword
    );

    // Get total number of active products
    int getTotalActiveProducts();

    // Get all available brands
    List<String> getAllBrands();

    // Get brands belonging to a category
    List<String> getBrandsByCategory(int categoryId);

    // Add a new product
    boolean addProduct(Product product);

    // Update product details
    boolean updateProduct(Product product);

    // Deactivate a product
    boolean deactivateProduct(int productId);

    // Activate a product
    boolean activateProduct(int productId);

}
