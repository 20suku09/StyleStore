
package com.stylestore.controller;

import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

import com.stylestore.dao.UserDAO;
import com.stylestore.dao.impl.UserDAOImpl;
import com.stylestore.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private UserDAO userDAO;

    @Override
    public void init() throws ServletException {
        userDAO = new UserDAOImpl();
    }

    // Display Login Page
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        String registered = request.getParameter("registered");

        if ("success".equals(registered)) {
            request.setAttribute(
                "successMessage",
                "Registration successful! Please login."
            );
        }

        request.getRequestDispatcher(
            "/WEB-INF/views/login.jsp"
        ).forward(request, response);
    }

    // Process Login Form
    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        if (email != null) {
            email = email.trim();
        }

        if (email == null || email.isEmpty()
                || password == null || password.isEmpty()) {

            request.setAttribute(
                "errorMessage",
                "Please enter both email and password."
            );

            request.getRequestDispatcher(
                "/WEB-INF/views/login.jsp"
            ).forward(request, response);

            return;
        }

        try {

            User user = userDAO.getUserByEmail(email);

            if (user == null || !verifyPassword(
                    password, user.getPassword())) {

                request.setAttribute(
                    "errorMessage",
                    "Invalid email or password."
                );

                request.getRequestDispatcher(
                    "/WEB-INF/views/login.jsp"
                ).forward(request, response);

                return;
            }

            // Create a fresh session after successful login
            HttpSession oldSession = request.getSession(false);

            if (oldSession != null) {
                oldSession.invalidate();
            }

            HttpSession session = request.getSession(true);

            session.setAttribute("loggedInUser", user);
            session.setAttribute("userId", user.getUserId());
            session.setAttribute("userName", user.getFullName());

            session.setMaxInactiveInterval(30 * 60);

            response.sendRedirect(
                request.getContextPath() + "/home"
            );

        } catch (NoSuchAlgorithmException e) {

            throw new ServletException(
                "Unable to verify the password.", e
            );
        }
    }

    // Verify the password against the stored PBKDF2 hash
    private boolean verifyPassword(String password, String storedPassword)
            throws NoSuchAlgorithmException {

        if (storedPassword == null) {
            return false;
        }

        String[] parts = storedPassword.split("\\$");

        if (parts.length != 4
                || !"pbkdf2_sha256".equals(parts[0])) {
            return false;
        }

        try {

            int iterations = Integer.parseInt(parts[1]);

            if (iterations <= 0 || iterations > 10000000) {
                return false;
            }

            byte[] salt = Base64.getDecoder().decode(parts[2]);
            byte[] expectedHash = Base64.getDecoder().decode(parts[3]);

            PBEKeySpec spec = new PBEKeySpec(
                password.toCharArray(),
                salt,
                iterations,
                expectedHash.length * 8
            );

            try {

                SecretKeyFactory factory =
                    SecretKeyFactory.getInstance(
                        "PBKDF2WithHmacSHA256"
                    );

                byte[] actualHash =
                    factory.generateSecret(spec).getEncoded();

                return MessageDigest.isEqual(
                    expectedHash,
                    actualHash
                );

            } finally {
                spec.clearPassword();
            }

        } catch (IllegalArgumentException e) {
            return false;
        } catch (java.security.spec.InvalidKeySpecException e) {
            throw new NoSuchAlgorithmException(
                "Password verification failed.", e
            );
        }
    }
}
