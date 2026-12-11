

package com.stylestore.dao;

import java.util.List;

import com.stylestore.model.CartItem;

public interface CartItemDAO {

    // Get all items belonging to a cart
    List<CartItem> getCartItems(int cartId);

    // Get a cart item using cart item ID
    CartItem getCartItemById(int cartItemId);

    // Get a cart item using cart ID and variant ID
    CartItem getCartItemByCartAndVariant(
            int cartId,
            int variantId
    );

    // Add an item to the cart
    boolean addCartItem(CartItem cartItem);

    // Update the quantity of a cart item
    boolean updateCartItemQuantity(
            int cartItemId,
            int quantity
    );

    // Remove an item using cart item ID
    boolean removeCartItem(int cartItemId);

    // Remove an item using cart ID and variant ID
    boolean removeCartItemByVariant(
            int cartId,
            int variantId
    );

    // Remove all items from a cart
    boolean clearCart(int cartId);

    // Get total number of items in a cart
    int getCartItemCount(int cartId);

}
