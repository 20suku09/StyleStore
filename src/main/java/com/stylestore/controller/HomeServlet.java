
package com.stylestore.controller;

import java.io.IOException;
import java.util.List;

import com.stylestore.dao.CategoryDAO;
import com.stylestore.dao.ProductDAO;

import com.stylestore.dao.impl.CategoryDAOImpl;
import com.stylestore.dao.impl.ProductDAOImpl;

import com.stylestore.model.Category;
import com.stylestore.model.Product;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/home")
public class HomeServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private CategoryDAO categoryDAO;
    private ProductDAO productDAO;


    // Initialize DAO objects
    @Override
    public void init() throws ServletException {

        categoryDAO = new CategoryDAOImpl();
        productDAO = new ProductDAOImpl();

    }


    // Handle homepage requests
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        // 1. Fetch all categories
        List<Category> categories =
                categoryDAO.getAllCategories();


        // 2. Fetch 8 active products for the homepage
        List<Product> featuredProducts =
                productDAO.getAllActiveProducts(1, 8);


        // 3. Store categories in request attributes
        request.setAttribute("categories", categories);


        // 4. Store featured products in request attributes
        request.setAttribute(
                "featuredProducts",
                featuredProducts
        );


        // 5. Forward request to homepage JSP
        request.getRequestDispatcher(
                "/WEB-INF/views/home.jsp"
        ).forward(request, response);

    }

}
