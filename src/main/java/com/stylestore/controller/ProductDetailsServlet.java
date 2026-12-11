
package com.stylestore.controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.stylestore.dao.ProductDAO;
import com.stylestore.dao.ProductVariantDAO;
import com.stylestore.dao.impl.ProductDAOImpl;
import com.stylestore.dao.impl.ProductVariantDAOImpl;
import com.stylestore.model.Product;
import com.stylestore.model.ProductVariant;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/product-details")
public class ProductDetailsServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private ProductDAO productDAO;
    private ProductVariantDAO productVariantDAO;

    @Override
    public void init() throws ServletException {

        productDAO = new ProductDAOImpl();
        productVariantDAO = new ProductVariantDAOImpl();

    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        // Get product ID from URL
        String productIdParameter = request.getParameter("productId");

        if (productIdParameter == null ||
            productIdParameter.trim().isEmpty()) {

            response.sendError(
                HttpServletResponse.SC_BAD_REQUEST,
                "Product ID is required."
            );

            return;
        }

        int productId;

        try {

            productId = Integer.parseInt(productIdParameter.trim());

            if (productId <= 0) {
                throw new NumberFormatException();
            }

        } catch (NumberFormatException e) {

            response.sendError(
                HttpServletResponse.SC_BAD_REQUEST,
                "Invalid product ID."
            );

            return;
        }


        // Fetch selected product
        Product product = productDAO.getProductById(productId);

        if (product == null || !product.isActive()) {

            response.sendError(
                HttpServletResponse.SC_NOT_FOUND,
                "Product not found."
            );

            return;
        }


        // Fetch available sizes
        List<ProductVariant> allVariants =
                productVariantDAO.getVariantsByProductId(productId);

        List<ProductVariant> availableVariants = new ArrayList<>();

        for (ProductVariant variant : allVariants) {

            if (variant.getStock() > 0) {
                availableVariants.add(variant);
            }

        }


        // Fetch related products from the same category
        List<Product> categoryProducts =
                productDAO.getProductsByCategory(product.getCategoryId());

        List<Product> relatedProducts = new ArrayList<>();

        for (Product relatedProduct : categoryProducts) {

            // Exclude the currently selected product
            if (relatedProduct.getProductId() != product.getProductId()
                    && relatedProduct.isActive()) {

                relatedProducts.add(relatedProduct);

            }

            // Display maximum 4 related products
            if (relatedProducts.size() == 4) {
                break;
            }

        }


        // Send data to JSP
        request.setAttribute("product", product);

        request.setAttribute("availableVariants", availableVariants);

        request.setAttribute("relatedProducts", relatedProducts);


        // Forward to Product Details page
        request.getRequestDispatcher(
            "/WEB-INF/views/product-details.jsp"
        ).forward(request, response);

    }

}
