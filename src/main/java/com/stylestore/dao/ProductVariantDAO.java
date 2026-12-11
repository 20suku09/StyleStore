
package com.stylestore.dao;

import java.util.List;

import com.stylestore.model.ProductVariant;

public interface ProductVariantDAO {

    // Get all variants of a product
    List<ProductVariant> getVariantsByProductId(int productId);

    // Get variant using variant ID
    ProductVariant getVariantById(int variantId);

    // Get variant using product ID and size
    ProductVariant getVariantByProductAndSize(
            int productId,
            String size
    );

    // Get available sizes for a product
    List<String> getAvailableSizes(int productId);

    // Check whether the requested quantity is in stock
    boolean isStockAvailable(int variantId, int quantity);

    // Get current stock quantity
    int getStockQuantity(int variantId);

    // Add a new product variant
    boolean addVariant(ProductVariant variant);

    // Update product variant details
    boolean updateVariant(ProductVariant variant);

    // Update stock quantity
    boolean updateStock(int variantId, int quantity);

    // Increase stock quantity
    boolean increaseStock(int variantId, int quantity);

    // Decrease stock quantity
    boolean decreaseStock(int variantId, int quantity);

    // Delete a product variant
    boolean deleteVariant(int variantId);

}
