
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>
        <c:out value="${product.productName}" /> | StyleStore
    </title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/style.css">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/product-details.css">

    <link rel="stylesheet"
          href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">
</head>

<body>

    <!-- Navbar -->
    <jsp:include page="/WEB-INF/views/partials/navbar.jsp" />

    <main class="product-details-section">

        <div class="container">

            <!-- Breadcrumb -->
            <div class="breadcrumb">

                <a href="${pageContext.request.contextPath}/home">
                    Home
                </a>

                <i class="fa-solid fa-chevron-right"></i>

                <a href="${pageContext.request.contextPath}/products">
                    Shop
                </a>

                <i class="fa-solid fa-chevron-right"></i>

                <span>
                    <c:out value="${product.productName}" />
                </span>

            </div>


            <!-- Product Details -->
            <div class="product-details-container">

              

                <!-- Product Image -->
<div class="product-image-section">
    <div class="main-product-image">

        <c:choose>
            <c:when test="${not empty product.imageUrl}">
                <img
                    src="${pageContext.request.contextPath}${product.imageUrl}"
                    alt="<c:out value='${product.productName}'/>">
            </c:when>

            <c:otherwise>
                <div class="image-placeholder">
                    <i class="fa-solid fa-shirt"></i>
                    <p>Product Image</p>
                </div>
            </c:otherwise>
        </c:choose>

    </div>
</div>


                <!-- Product Information -->
                <div class="product-info-section">

                    <!-- Brand -->
                    <p class="product-brand">
                        <c:out value="${product.brand}" />
                    </p>


                    <!-- Product Name -->
                    <h1 class="product-title">
                        <c:out value="${product.productName}" />
                    </h1>


                    <!-- Product Price -->
                    <div class="product-price">
                        ₹ <c:out value="${product.price}" />
                    </div>


                    <!-- Product Description -->
                    <div class="product-description">

                        <h3>Product Description</h3>

                        <p>

                            <c:choose>

                                <c:when test="${not empty product.description}">

                                    <c:out value="${product.description}" />

                                </c:when>

                                <c:otherwise>

                                    No description available for this product.

                                </c:otherwise>

                            </c:choose>

                        </p>

                    </div>


                    <!-- Size Selection -->
                    <div class="product-size-section">

                        <h3>Select Size</h3>

                        <c:choose>

                            <c:when test="${not empty availableVariants}">

                                <form action="${pageContext.request.contextPath}/cart"
                                      method="post">

                                    <!-- Action -->
                                    <input type="hidden"
                                           name="action"
                                           value="add">


                                    <!-- Available Sizes -->
                                    <div class="size-options">

                                        <c:forEach var="variant"
                                                   items="${availableVariants}">

                                            <label class="size-option">

                                                <input type="radio"
                                                       name="variantId"
                                                       value="${variant.variantId}"
                                                       required>

                                                <span>
                                                    <c:out value="${variant.size}" />
                                                </span>

                                            </label>

                                        </c:forEach>

                                    </div>


                                    <!-- Quantity and Buttons -->
                                    <div class="product-action">

                                        <!-- Quantity -->
                                        <div class="quantity-section">

                                            <label for="quantity">
                                                Quantity
                                            </label>

                                            <input type="number"
                                                   id="quantity"
                                                   name="quantity"
                                                   value="1"
                                                   min="1"
                                                   required>

                                        </div>


                                        <!-- Action Buttons -->
                                        <div class="product-buttons">

                                            <!-- Add to Cart -->
                                            <button type="submit"
                                                    class="add-to-cart-btn">

                                                <i class="fa-solid fa-cart-shopping"></i>

                                                Add to Cart

                                            </button>

                                            <!-- Back to Products -->
                                            <a href="${pageContext.request.contextPath}/products"
                                               class="back-to-products-btn">

                                                <i class="fa-solid fa-arrow-left"></i>

                                                Back to Products

                                            </a>

                                        </div>

                                    </div>

                                </form>

                            </c:when>


                            <c:otherwise>

                                <p class="no-sizes">
                                    Currently unavailable
                                </p>

                                <a href="${pageContext.request.contextPath}/products"
                                   class="back-to-products-btn">

                                    <i class="fa-solid fa-arrow-left"></i>

                                    Back to Products

                                </a>

                            </c:otherwise>

                        </c:choose>

                    </div>

                </div>

            </div>


            <!-- =====================================
                 RELATED PRODUCTS
            ====================================== -->

            <section class="related-products-section">

                <div class="related-products-heading">

                    <h2>Related Products</h2>

                    <p>
                        You may also like these products
                    </p>

                </div>


                <c:choose>

                    <c:when test="${not empty relatedProducts}">

                        <div class="related-products-grid">

                            <c:forEach var="relatedProduct"
                                       items="${relatedProducts}">

                                <div class="related-product-card">

                                    <!-- Related Product Image -->
<a href="${pageContext.request.contextPath}/product-details?productId=${relatedProduct.productId}"
   class="related-product-image">

    <c:choose>
        <c:when test="${not empty relatedProduct.imageUrl}">
            <img
                src="${pageContext.request.contextPath}${relatedProduct.imageUrl}"
                alt="<c:out value='${relatedProduct.productName}'/>">
        </c:when>

        <c:otherwise>
            <i class="fa-solid fa-shirt"></i>
        </c:otherwise>
    </c:choose>

</a>


                                    <!-- Product Information -->
                                    <div class="related-product-info">

                                        <p class="related-product-brand">
                                            <c:out value="${relatedProduct.brand}" />
                                        </p>

                                        <h3>

                                            <a href="${pageContext.request.contextPath}/product-details?productId=${relatedProduct.productId}">

                                                <c:out value="${relatedProduct.productName}" />

                                            </a>

                                        </h3>

                                        <p class="related-product-price">

                                            ₹ <c:out value="${relatedProduct.price}" />

                                        </p>


                                        <!-- View Product -->
                                        <a href="${pageContext.request.contextPath}/product-details?productId=${relatedProduct.productId}"
                                           class="view-product-btn">

                                            View Product

                                            <i class="fa-solid fa-arrow-right"></i>

                                        </a>

                                    </div>

                                </div>

                            </c:forEach>

                        </div>

                    </c:when>


                    <c:otherwise>

                        <div class="no-related-products">

                            <p>
                                No related products available at the moment.
                            </p>

                        </div>

                    </c:otherwise>

                </c:choose>

            </section>

        </div>

    </main>


    <!-- Footer -->
    <jsp:include page="/WEB-INF/views/partials/footer.jsp" />

</body>
</html>
