
package com.stylestore.controller;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import com.stylestore.dao.UserDAO;
import com.stylestore.dao.impl.UserDAOImpl;
import com.stylestore.model.User;

@WebServlet("/update-profile")
public class UpdateProfileServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private UserDAO userDAO;

    @Override
    public void init() {
        userDAO = new UserDAOImpl();
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        // Check login
        if (session == null || session.getAttribute("userId") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        int userId = (Integer) session.getAttribute("userId");

        // Get existing user
        User user = userDAO.getUserById(userId);

        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/logout");
            return;
        }

        // Get form values
        String fullName = request.getParameter("fullName");
        String phone = request.getParameter("phone");
        String address = request.getParameter("address");
        String city = request.getParameter("city");
        String state = request.getParameter("state");
        String country = request.getParameter("country");
        String pincode = request.getParameter("pincode");

        // Validate required fields
        if (isEmpty(fullName) || isEmpty(phone) ||
            isEmpty(address) || isEmpty(city) ||
            isEmpty(state) || isEmpty(country) ||
            isEmpty(pincode)) {

            request.setAttribute("errorMessage",
                    "Please fill in all required fields.");

            request.setAttribute("user", user);

            request.getRequestDispatcher(
                    "/WEB-INF/views/profile.jsp"
            ).forward(request, response);

            return;
        }

        // Validate pincode
        if (!pincode.trim().matches("[0-9]{6}")) {

            request.setAttribute("errorMessage",
                    "Pincode must contain exactly 6 digits.");

            request.setAttribute("user", user);

            request.getRequestDispatcher(
                    "/WEB-INF/views/profile.jsp"
            ).forward(request, response);

            return;
        }

        // Update user details
        user.setFullName(fullName.trim());
        user.setPhone(phone.trim());
        user.setAddress(address.trim());
        user.setCity(city.trim());
        user.setState(state.trim());
        user.setCountry(country.trim());
        user.setPincode(pincode.trim());

        boolean updated = userDAO.updateUserProfile(user);

        if (updated) {

            // Update session username
            session.setAttribute("userName", user.getFullName());

            response.sendRedirect(
                    request.getContextPath() + "/profile?success=true"
            );

        } else {

            request.setAttribute("errorMessage",
                    "Unable to update your profile. Please try again.");

            request.setAttribute("user", user);

            request.getRequestDispatcher(
                    "/WEB-INF/views/profile.jsp"
            ).forward(request, response);
        }
    }

    private boolean isEmpty(String value) {
        return value == null || value.trim().isEmpty();
    }
}
