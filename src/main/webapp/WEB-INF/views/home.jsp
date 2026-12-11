
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="en">

<head>

    <meta charset="UTF-8">

    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <title>StyleStore | Fashion for Everyone</title>

    <!-- Common CSS -->
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/style.css">

    <!-- Homepage CSS -->
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/home.css">

    <!-- Font Awesome Icons -->
    <link rel="stylesheet"
          href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.1/css/all.min.css">

</head>

<body>

    <!-- ==============================
         NAVIGATION BAR
    =============================== -->

    <jsp:include page="/WEB-INF/views/partials/navbar.jsp" />


    <main class="home-page">

        <!-- ==============================
             HERO SECTION
        =============================== -->

        <section class="hero-section">

            <div class="hero-content">

                <span class="hero-label">
                    New Collection 2026
                </span>

                <h1>
                    Discover Your
                    <span>Perfect Style</span>
                </h1>

                <p>
                    Explore the latest fashion trends and
                    discover outfits that express your
                    personality. Find your style with StyleStore.
                </p>

                <a href="${pageContext.request.contextPath}/products"
                   class="hero-button">

                    Shop Now
                    <i class="fa-solid fa-arrow-right"></i>

                </a>

            </div>

        </section>


        <!-- ==============================
             CATEGORY SECTION
        =============================== -->

        <section class="home-section">

            <div class="section-heading">

                <div>
                    <h2>Shop by Category</h2>

                    <p>
                        Explore our collection by category.
                    </p>
                </div>

                <a href="${pageContext.request.contextPath}/products"
                   class="section-link">

                    View All
                    <i class="fa-solid fa-arrow-right"></i>

                </a>

            </div>


            <div class="category-grid">

                <c:choose>

                    <c:when test="${not empty categories}">

                        <c:forEach var="category"
                                   items="${categories}">

                            <a href="${pageContext.request.contextPath}/products?categoryId=${category.categoryId}"
                               class="category-card">

                                
<div class="category-icon">

    <c:choose>

        <c:when test="${category.categoryName eq 'Accessories'}">
            <img src="${pageContext.request.contextPath}/assets/images/accessories-category.jpg"
                 alt="Accessories">
        </c:when>

        <c:when test="${category.categoryName eq 'Footwear'}">
            <img src="${pageContext.request.contextPath}/assets/images/footwear-category.jpg"
                 alt="Footwear">
        </c:when>

        <c:when test="${category.categoryName eq 'Kids Clothing'}">
            <img src="${pageContext.request.contextPath}/assets/images/kids-category.jpg"
                 alt="Kids Clothing">
        </c:when>

        <c:when test="${category.categoryName eq 'Men Clothing'}">
            <img src="${pageContext.request.contextPath}/assets/images/men-category.jpg"
                 alt="Men Clothing">
        </c:when>

        <c:when test="${category.categoryName eq 'Women Clothing'}">
            <img src="${pageContext.request.contextPath}/assets/images/women-category.jpg"
                 alt="Women Clothing">
        </c:when>

        <c:otherwise>
            <i class="fa-solid fa-shirt"></i>
        </c:otherwise>

    </c:choose>

</div>
                                

                                <h3>
                                    <c:out value="${category.categoryName}" />
                                </h3>

                            </a>

                        </c:forEach>

                    </c:when>

                    <c:otherwise>

                        <div class="empty-products">
                            No categories are available right now.
                        </div>

                    </c:otherwise>

                </c:choose>

            </div>

        </section>


        <!-- ==============================
             FEATURED PRODUCTS SECTION
        =============================== -->

        <section class="home-section">

            <div class="section-heading">

                <div>
                    <h2>Featured Products</h2>

                    <p>
                        Discover some of our latest fashion collections.
                    </p>
                </div>

                <a href="${pageContext.request.contextPath}/products"
                   class="section-link">

                    View All
                    <i class="fa-solid fa-arrow-right"></i>

                </a>

            </div>


            <div class="product-grid">

                <c:choose>

                    <c:when test="${not empty featuredProducts}">

                        <c:forEach var="product"
                                   items="${featuredProducts}">

                            <div class="product-card">

                               <!-- Product Image -->
<div class="product-image">

    <c:choose>
        <c:when test="${not empty product.imageUrl}">
            <img
                src="${pageContext.request.contextPath}${product.imageUrl}"
                alt="<c:out value='${product.productName}'/>"
                class="product-img">
        </c:when>

        <c:otherwise>
            <div class="product-image-placeholder">
                <i class="fa-regular fa-image"></i>
                <span>Product Image</span>
            </div>
        </c:otherwise>
    </c:choose>

</div>

                                <!-- Product Information -->
                                <div class="product-details">

                                    <p class="product-brand">

                                        <c:out value="${product.brand}" />

                                    </p>


                                    <h3 class="product-name">

                                        <c:out value="${product.productName}" />

                                    </h3>


                                    <p class="product-price">

                                        ₹ <c:out value="${product.price}" />

                                    </p>


                                    <a href="${pageContext.request.contextPath}/product-details?productId=${product.productId}"
                                       class="product-view-button">

                                        View Details

                                    </a>

                                </div>

                            </div>

                        </c:forEach>

                    </c:when>

                    <c:otherwise>

                        <div class="empty-products">

                            <i class="fa-solid fa-box-open"></i>

                            <p>
                                No products are available right now.
                                Please check back later.
                            </p>

                        </div>

                    </c:otherwise>

                </c:choose>

            </div>

        </section>

    </main>


    <!-- ==============================
         FOOTER
    =============================== -->

    <jsp:include page="/WEB-INF/views/partials/footer.jsp" />


</body>

</html>
