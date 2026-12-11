
package com.stylestore.dao;

import com.stylestore.model.User;

public interface UserDAO {

    // Register a new user
    boolean registerUser(User user);

    // Find user using email (for login)
    User getUserByEmail(String email);

    // Find user using user ID
    User getUserById(int userId);

    // Check whether email is already registered
    boolean emailExists(String email);
    
 // Check whether phone number is already registered
    boolean phoneExists(String phone);

    // Update user profile details
    boolean updateUserProfile(User user);

    // Update user password
    boolean updatePassword(int userId, String newPassword);
}
