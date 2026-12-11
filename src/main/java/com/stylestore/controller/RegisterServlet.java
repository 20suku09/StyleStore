
package com.stylestore.controller;

import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.InvalidKeySpecException;
import java.util.Base64;
import java.util.regex.Pattern;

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

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private UserDAO userDAO;

    private static final int ITERATIONS = 600000;
    private static final int KEY_LENGTH = 256;

    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

    private static final Pattern PHONE_PATTERN =
            Pattern.compile("^[0-9]{10}$");

    private static final Pattern PINCODE_PATTERN =
            Pattern.compile("^[0-9]{6}$");

    @Override
    public void init() throws ServletException {
        userDAO = new UserDAOImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        request.getRequestDispatcher(
                "/WEB-INF/views/register.jsp"
        ).forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String fullName = trim(request.getParameter("fullName"));
        String email = trim(request.getParameter("email"));
        String phone = trim(request.getParameter("phone"));

        String password = request.getParameter("password");
        String confirmPassword = request.getParameter("confirmPassword");

        String address = trim(request.getParameter("address"));
        String city = trim(request.getParameter("city"));
        String state = trim(request.getParameter("state"));
        String pincode = trim(request.getParameter("pincode"));
        String country = trim(request.getParameter("country"));

        // Validate required fields
        if (isEmpty(fullName) || isEmpty(email) || isEmpty(phone)
                || isEmpty(password) || isEmpty(confirmPassword)
                || isEmpty(address) || isEmpty(city)
                || isEmpty(state) || isEmpty(pincode)
                || isEmpty(country)) {

            setError(request, "All fields are required.");
            forwardToRegister(request, response);
            return;
        }

        // Validate name
        if (fullName.length() < 2 || fullName.length() > 100) {
            setError(request, "Name must contain between 2 and 100 characters.");
            forwardToRegister(request, response);
            return;
        }

        // Validate email
        if (!EMAIL_PATTERN.matcher(email).matches() || email.length() > 150) {
            setError(request, "Please enter a valid email address.");
            forwardToRegister(request, response);
            return;
        }

        // Validate phone
        if (!PHONE_PATTERN.matcher(phone).matches()) {
            setError(request, "Phone number must contain exactly 10 digits.");
            forwardToRegister(request, response);
            return;
        }

        // Validate password
        if (password.length() < 8 || password.length() > 128) {
            setError(request, "Password must contain 8 to 128 characters.");
            forwardToRegister(request, response);
            return;
        }

        if (!password.equals(confirmPassword)) {
            setError(request, "Password and confirm password do not match.");
            forwardToRegister(request, response);
            return;
        }

        // Validate pincode
        if (!PINCODE_PATTERN.matcher(pincode).matches()) {
            setError(request, "Pincode must contain exactly 6 digits.");
            forwardToRegister(request, response);
            return;
        }

        // Validate address fields
        if (address.length() > 500 || city.length() > 100
                || state.length() > 100 || country.length() > 100) {

            setError(request, "One or more address fields exceed the allowed length.");
            forwardToRegister(request, response);
            return;
        }

        // Check duplicate email
        if (userDAO.emailExists(email)) {
            setError(request, "This email address is already registered.");
            forwardToRegister(request, response);
            return;
        }

        // Check duplicate phone
        if (userDAO.phoneExists(phone)) {
            setError(request, "This phone number is already registered.");
            forwardToRegister(request, response);
            return;
        }

        try {

            String hashedPassword = hashPassword(password);

            User user = new User();

            user.setFullName(fullName);
            user.setEmail(email);
            user.setPhone(phone);
            user.setPassword(hashedPassword);

            user.setAddress(address);
            user.setCity(city);
            user.setState(state);
            user.setPincode(pincode);
            user.setCountry(country);

            boolean registered = userDAO.registerUser(user);

            if (registered) {

                response.sendRedirect(
                        request.getContextPath() + "/login?registered=success"
                );

            } else {

                setError(request, "Registration failed. Please try again.");
                forwardToRegister(request, response);
            }

        } catch (NoSuchAlgorithmException | InvalidKeySpecException e) {

            throw new ServletException(
                    "Unable to secure the password.", e
            );
        }
    }

    // Password hashing
    private String hashPassword(String password)
            throws NoSuchAlgorithmException, InvalidKeySpecException {

        byte[] salt = new byte[16];

        SecureRandom random = new SecureRandom();
        random.nextBytes(salt);

        PBEKeySpec spec = new PBEKeySpec(
                password.toCharArray(),
                salt,
                ITERATIONS,
                KEY_LENGTH
        );

        try {

            SecretKeyFactory factory =
                    SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");

            byte[] hash = factory.generateSecret(spec).getEncoded();

            return "pbkdf2_sha256$"
                    + ITERATIONS + "$"
                    + Base64.getEncoder().encodeToString(salt) + "$"
                    + Base64.getEncoder().encodeToString(hash);

        } finally {
            spec.clearPassword();
        }
    }

    private void forwardToRegister(HttpServletRequest request,
                                   HttpServletResponse response)
                                   throws ServletException, IOException {

        request.getRequestDispatcher(
                "/WEB-INF/views/register.jsp"
        ).forward(request, response);
    }

    private void setError(HttpServletRequest request, String message) {
        request.setAttribute("errorMessage", message);
    }

    private String trim(String value) {
        return value == null ? null : value.trim();
    }

    private boolean isEmpty(String value) {
        return value == null || value.trim().isEmpty();
    }
}
