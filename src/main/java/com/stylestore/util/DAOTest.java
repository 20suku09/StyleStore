package com.stylestore.util;

import java.math.BigDecimal;
import java.util.List;

import com.stylestore.dao.*;
import com.stylestore.dao.impl.*;
import com.stylestore.model.*;
import com.stylestore.util.DBConnection;

public class DAOTest {

    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {

        System.out.println("========================================");
        System.out.println("       STYLESTORE DAO LAYER TEST");
        System.out.println("========================================");

        // 1. Database Connection
        testDatabaseConnection();

        // 2. User DAO
        testUserDAO();

        // 3. Category DAO
        testCategoryDAO();

        // 4. Product DAO
        testProductDAO();

        // 5. Product Variant DAO
        testProductVariantDAO();

        // 6. Product Image DAO
  //      testProductImageDAO();

        // 7. Cart DAO
        testCartDAO();

        // 8. Cart Item DAO
        testCartItemDAO();

        // 9. Order DAO
        testOrderDAO();

        // 10. Order Item DAO
        testOrderItemDAO();

        // Final Report
        printFinalReport();
    }

    private static void testDatabaseConnection() {

        System.out.println("\n--- DATABASE CONNECTION ---");

        try (java.sql.Connection con = DBConnection.getConnection()) {

            check("Database connection", con != null);

        } catch (Exception e) {
            check("Database connection", false);
            e.printStackTrace();
        }
    }

    private static void testUserDAO() {

        System.out.println("\n--- USER DAO ---");

        UserDAO dao = new UserDAOImpl();

        try {
            User user = dao.getUserById(1);
            check("Get user by ID", user != null);

            User emailUser = dao.getUserByEmail("rahul@gmail.com");
            check("Get user by email", emailUser != null);

            boolean exists = dao.emailExists("rahul@gmail.com");
            check("Check existing email", exists);

            boolean notExists = dao.emailExists(
                    "notregistered@example.com");
            check("Check non-existing email", !notExists);

        } catch (Exception e) {
            check("User DAO operations", false);
            e.printStackTrace();
        }
    }

    private static void testCategoryDAO() {

        System.out.println("\n--- CATEGORY DAO ---");

        CategoryDAO dao = new CategoryDAOImpl();

        try {
            List<Category> categories = dao.getAllCategories();
            check("Get all categories",
                    categories != null && !categories.isEmpty());

            Category category = dao.getCategoryById(1);
            check("Get category by ID", category != null);

            Category categoryByName =
                    dao.getCategoryByName("Men Clothing");

            check("Get category by name", categoryByName != null);

        } catch (Exception e) {
            check("Category DAO operations", false);
            e.printStackTrace();
        }
    }

    private static void testProductDAO() {

        System.out.println("\n--- PRODUCT DAO ---");

        ProductDAO dao = new ProductDAOImpl();

        try {
            List<Product> products = dao.getAllActiveProducts();
            check("Get all active products",
                    products != null && !products.isEmpty());

            List<Product> paginated =
                    dao.getAllActiveProducts(1, 5);

            check("Get paginated products",
                    paginated != null && !paginated.isEmpty());

            Product product = dao.getProductById(1);
            check("Get product by ID", product != null);

            List<Product> categoryProducts =
                    dao.getProductsByCategory(1);

            check("Get products by category",
                    categoryProducts != null
                    && !categoryProducts.isEmpty());

            List<Product> searchResults =
                    dao.searchProducts("T-Shirt");

            check("Search products",
                    searchResults != null
                    && !searchResults.isEmpty());

            List<Product> brandProducts =
                    dao.getProductsByBrand("Roadster");

            check("Get products by brand",
                    brandProducts != null
                    && !brandProducts.isEmpty());

            List<Product> filtered =
                    dao.filterProducts(
                            1,
                            null,
                            new BigDecimal("0"),
                            new BigDecimal("2000"),
                            null
                    );

            check("Filter products",
                    filtered != null && !filtered.isEmpty());

            List<Product> sorted =
                    dao.getFilteredProducts(
                            null,
                            null,
                            null,
                            null,
                            null,
                            null,
                            "price_asc",
                            1,
                            5
                    );

            check("Sort and paginate products",
                    sorted != null && !sorted.isEmpty());

            int total = dao.getTotalActiveProducts();
            check("Count active products", total > 0);

            int filteredCount = dao.countFilteredProducts(
                    1, null, null, null, null, null);

            check("Count filtered products", filteredCount > 0);

            List<String> brands = dao.getAllBrands();
            check("Get all brands",
                    brands != null && !brands.isEmpty());

            List<String> categoryBrands =
                    dao.getBrandsByCategory(1);

            check("Get brands by category",
                    categoryBrands != null
                    && !categoryBrands.isEmpty());

        } catch (Exception e) {
            check("Product DAO operations", false);
            e.printStackTrace();
        }
    }

    private static void testProductVariantDAO() {

        System.out.println("\n--- PRODUCT VARIANT DAO ---");

        ProductVariantDAO dao = new ProductVariantDAOImpl();

        try {
            List<ProductVariant> variants =
                    dao.getVariantsByProductId(1);

            check("Get variants by product",
                    variants != null && !variants.isEmpty());

            ProductVariant variant = dao.getVariantById(2);
            check("Get variant by ID", variant != null);

            ProductVariant sizeVariant =
                    dao.getVariantByProductAndSize(1, "M");

            check("Get variant by product and size",
                    sizeVariant != null);

            List<String> sizes = dao.getAvailableSizes(1);

            check("Get available sizes",
                    sizes != null && !sizes.isEmpty());

            boolean stockAvailable =
                    dao.isStockAvailable(2, 1);

            check("Check available stock", stockAvailable);

            int stock = dao.getStockQuantity(2);
            check("Get stock quantity", stock >= 0);

        } catch (Exception e) {
            check("Product Variant DAO operations", false);
            e.printStackTrace();
        }
    }

//    private static void testProductImageDAO() {
//
//        System.out.println("\n--- PRODUCT IMAGE DAO ---");
//
//        ProductImageDAO dao = new ProductImageDAOImpl();
//
//        try {
//            List<String> images = dao.getImagesByProductId(1);
//
//            check("Get product images",
//                    images != null && !images.isEmpty());
//
//            String primaryImage =
//                    dao.getPrimaryImageByProductId(1);
//
//            check("Get primary product image",
//                    primaryImage != null
//                    && !primaryImage.isEmpty());
//
//        } catch (Exception e) {
//            check("Product Image DAO operations", false);
//            e.printStackTrace();
//        }
//    }

    private static void testCartDAO() {

        System.out.println("\n--- CART DAO ---");

        CartDAO dao = new CartDAOImpl();

        try {
            Cart cart = dao.getCartByUserId(1);
            check("Get cart by user ID", cart != null);

            Cart cartById = dao.getCartById(1);
            check("Get cart by cart ID", cartById != null);

        } catch (Exception e) {
            check("Cart DAO operations", false);
            e.printStackTrace();
        }
    }

    private static void testCartItemDAO() {

        System.out.println("\n--- CART ITEM DAO ---");

        CartItemDAO dao = new CartItemDAOImpl();

        try {
            List<CartItem> items = dao.getCartItems(1);

            check("Get cart items",
                    items != null && !items.isEmpty());

            CartItem item = dao.getCartItemById(1);
            check("Get cart item by ID", item != null);

            CartItem cartVariant =
                    dao.getCartItemByCartAndVariant(1, 2);

            check("Get cart item by cart and variant",
                    cartVariant != null);

            int count = dao.getCartItemCount(1);
            check("Get cart item count", count > 0);

        } catch (Exception e) {
            check("Cart Item DAO operations", false);
            e.printStackTrace();
        }
    }

    private static void testOrderDAO() {

        System.out.println("\n--- ORDER DAO ---");

        OrderDAO dao = new OrderDAOImpl();

        try {
            Order order = dao.getOrderById(1);
            check("Get order by ID", order != null);

            Order userOrder =
                    dao.getOrderByIdAndUserId(1, 1);

            check("Get order by order ID and user ID",
                    userOrder != null);

            List<Order> orders = dao.getOrdersByUserId(1);

            check("Get orders by user",
                    orders != null && !orders.isEmpty());

            List<Order> paginated =
                    dao.getOrdersByUserId(1, 1, 5);

            check("Get paginated orders",
                    paginated != null && !paginated.isEmpty());

            int count = dao.countOrdersByUserId(1);
            check("Count user orders", count > 0);

        } catch (Exception e) {
            check("Order DAO operations", false);
            e.printStackTrace();
        }
    }

    private static void testOrderItemDAO() {

        System.out.println("\n--- ORDER ITEM DAO ---");

        OrderItemDAO dao = new OrderItemDAOImpl();

        try {
            List<OrderItem> items =
                    dao.getOrderItemsByOrderId(1);

            check("Get order items",
                    items != null && !items.isEmpty());

            OrderItem item = dao.getOrderItemById(1);
            check("Get order item by ID", item != null);

        } catch (Exception e) {
            check("Order Item DAO operations", false);
            e.printStackTrace();
        }
    }

    private static void check(String operation, boolean result) {

        if (result) {
            passed++;
            System.out.println("[PASS] " + operation);
        } else {
            failed++;
            System.out.println("[FAIL] " + operation);
        }
    }

    private static void printFinalReport() {

        System.out.println("\n========================================");
        System.out.println("             TEST SUMMARY");
        System.out.println("========================================");

        System.out.println("Passed tests : " + passed);
        System.out.println("Failed tests : " + failed);
        System.out.println("Total tests  : " + (passed + failed));

        System.out.println("========================================");

        if (failed == 0) {
            System.out.println("ALL TESTS PASSED!");
        } else {
            System.out.println("SOME TESTS FAILED!");
        }

        System.out.println("========================================");
    }
}
