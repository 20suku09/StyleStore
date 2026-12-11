
package com.stylestore.controller;

import java.io.IOException;
import java.math.BigDecimal;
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

@WebServlet("/products")
public class ProductServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private CategoryDAO categoryDAO;
    private ProductDAO productDAO;

    private static final int PAGE_SIZE = 12;


    // Initialize DAO objects
    @Override
    public void init() throws ServletException {

        categoryDAO = new CategoryDAOImpl();
        productDAO = new ProductDAOImpl();

    }


    // Handle products page requests
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        // 1. Get filter parameters from the request

        Integer categoryId = parseInteger(
                request.getParameter("categoryId")
        );

        String brand = normalize(
                request.getParameter("brand")
        );

        BigDecimal minPrice = parseBigDecimal(
                request.getParameter("minPrice")
        );

        BigDecimal maxPrice = parseBigDecimal(
                request.getParameter("maxPrice")
        );

        String size = normalize(
                request.getParameter("size")
        );

        String keyword = normalize(
                request.getParameter("keyword")
        );


        // 2. Get sorting parameter

        String sortBy = normalize(
                request.getParameter("sortBy")
        );

        if (sortBy == null ||
            !(sortBy.equals("default") ||
              sortBy.equals("price_low_to_high") ||
              sortBy.equals("price_high_to_low") ||
              sortBy.equals("newest"))) {

            sortBy = "default";
        }


        // 3. Get pagination parameter

        Integer requestedPage = parseInteger(
                request.getParameter("pageNumber")
        );

        int pageNumber = (requestedPage == null ||
                          requestedPage < 1)
                          ? 1 : requestedPage;


        // 4. Fetch all categories

        List<Category> categories =
                categoryDAO.getAllCategories();


        // 5. Fetch brands

        List<String> brands;

        if (categoryId != null && categoryId > 0) {

            brands = productDAO.getBrandsByCategory(categoryId);

        } else {

            brands = productDAO.getAllBrands();

        }


        // 6. Fetch filtered products

        List<Product> products =
                productDAO.getFilteredProducts(
                        categoryId,
                        brand,
                        minPrice,
                        maxPrice,
                        size,
                        keyword,
                        sortBy,
                        pageNumber,
                        PAGE_SIZE
                );


        // 7. Count matching products

        int totalProducts =
                productDAO.countFilteredProducts(
                        categoryId,
                        brand,
                        minPrice,
                        maxPrice,
                        size,
                        keyword
                );


        // 8. Calculate total pages

        int totalPages = (int) Math.ceil(
                (double) totalProducts / PAGE_SIZE
        );


        // 9. Correct page number if it exceeds total pages

        if (totalPages > 0 && pageNumber > totalPages) {

            pageNumber = totalPages;

            products = productDAO.getFilteredProducts(
                    categoryId,
                    brand,
                    minPrice,
                    maxPrice,
                    size,
                    keyword,
                    sortBy,
                    pageNumber,
                    PAGE_SIZE
            );

        }


        // 10. Store data in request attributes

        request.setAttribute("categories", categories);

        request.setAttribute("brands", brands);

        request.setAttribute("products", products);

        request.setAttribute("categoryId", categoryId);

        request.setAttribute("brand", brand);

        request.setAttribute("minPrice", minPrice);

        request.setAttribute("maxPrice", maxPrice);

        request.setAttribute("size", size);

        request.setAttribute("keyword", keyword);

        request.setAttribute("sortBy", sortBy);

        request.setAttribute("pageNumber", pageNumber);

        request.setAttribute("pageSize", PAGE_SIZE);

        request.setAttribute("totalProducts", totalProducts);

        request.setAttribute("totalPages", totalPages);


        // 11. Forward request to products JSP

        request.getRequestDispatcher(
                "/WEB-INF/views/products.jsp"
        ).forward(request, response);

    }


    // Convert string to Integer safely
    private Integer parseInteger(String value) {

        try {

            if (value == null || value.trim().isEmpty()) {
                return null;
            }

            return Integer.parseInt(value.trim());

        } catch (NumberFormatException e) {

            return null;

        }

    }


    // Convert string to BigDecimal safely
    private BigDecimal parseBigDecimal(String value) {

        try {

            if (value == null || value.trim().isEmpty()) {
                return null;
            }

            return new BigDecimal(value.trim());

        } catch (NumberFormatException e) {

            return null;

        }

    }


    // Convert empty strings to null
    private String normalize(String value) {

        if (value == null || value.trim().isEmpty()) {
            return null;
        }

        return value.trim();

    }

}
