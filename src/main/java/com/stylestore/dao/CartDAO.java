

package com.stylestore.dao;

import com.stylestore.model.Cart;

public interface CartDAO {

    // Get cart belonging to a user
    Cart getCartByUserId(int userId);

    // Get cart using cart ID
    Cart getCartById(int cartId);

    // Create a new cart for a user
    boolean createCart(int userId);

    // Get existing cart or create a new one if it does not exist
    Cart getOrCreateCart(int userId);

    // Delete a cart using cart ID
    boolean deleteCart(int cartId);

}
