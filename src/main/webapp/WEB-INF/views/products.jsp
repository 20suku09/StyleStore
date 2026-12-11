
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="en">

<head>

    <meta charset="UTF-8">

    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <title>Shop Products | StyleStore</title>

    <!-- Common CSS -->
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/style.css">

    <!-- Products CSS -->
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/products.css">

    <!-- Font Awesome -->
    <link rel="stylesheet"
          href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.1/css/all.min.css">

</head>

<body>

    <!-- Navbar -->
    <jsp:include page="/WEB-INF/views/partials/navbar.jsp" />


    <main class="products-page">

        <!-- Page Heading -->
        <section class="products-header">

            <h1>Explore Our Collection</h1>

            <p>
                Discover fashion that matches your style.
            </p>

        </section>


        <section class="products-layout">

            <!-- =================================
                 FILTER SIDEBAR
            ================================== -->

            <aside class="filter-sidebar">

                <div class="filter-heading">

                    <h2>
                        <i class="fa-solid fa-sliders"></i>
                        Filters
                    </h2>

                    <a href="${pageContext.request.contextPath}/products">
                        Clear All
                    </a>

                </div>


                <form action="${pageContext.request.contextPath}/products"
                      method="get"
                      class="filter-form">


                    <!-- Search Filter -->

                    <div class="filter-group">

                        <h3>Search Products</h3>

                        <input
                            type="text"
                            name="keyword"
                            placeholder="Search products..."
                            value="<c:out value='${keyword}'/>">

                    </div>


                    <!-- Category Filter -->

                    <div class="filter-group">

                        <h3>Category</h3>

                        <select name="categoryId">

                            <option value="">
                                All Categories
                            </option>

                            <c:forEach var="category"
                                       items="${categories}">

                                <option
                                    value="${category.categoryId}"
                                    <c:if test="${categoryId == category.categoryId}">
                                        selected
                                    </c:if>>

                                    <c:out value="${category.categoryName}" />

                                </option>

                            </c:forEach>

                        </select>

                    </div>


                    <!-- Brand Filter -->

                    <div class="filter-group">

                        <h3>Brand</h3>

                        <select name="brand">

                            <option value="">
                                All Brands
                            </option>

                            <c:forEach var="brandName"
                                       items="${brands}">

                                <option
                                    value="<c:out value='${brandName}'/>"
                                    <c:if test="${brand == brandName}">
                                        selected
                                    </c:if>>

                                    <c:out value="${brandName}" />

                                </option>

                            </c:forEach>

                        </select>

                    </div>


                    <!-- Price Filter -->

                    <div class="filter-group">

                        <h3>Price Range</h3>

                        <div class="price-inputs">

                            <input
                                type="number"
                                name="minPrice"
                                placeholder="Min ₹"
                                min="0"
                                step="0.01"
                                value="${minPrice}">

                            <input
                                type="number"
                                name="maxPrice"
                                placeholder="Max ₹"
                                min="0"
                                step="0.01"
                                value="${maxPrice}">

                        </div>

                    </div>


                    <!-- Size Filter -->

                    <div class="filter-group">

                        <h3>Size</h3>

                        <select name="size">

                            <option value="">
                                All Sizes
                            </option>

                          <c:forTokens var="availableSize" items="XS,S,M,L,XL,XXL" delims=",">

    <option value="${availableSize}"
        <c:if test="${size == availableSize}">selected</c:if>>
        ${availableSize}
    </option>

</c:forTokens>

                        </select>

                    </div>


                    <!-- Sorting Filter -->

                    <div class="filter-group">

                        <h3>Sort By</h3>

                        <select name="sortBy">

                            <option value="default"
                                <c:if test="${sortBy == 'default'}">
                                    selected
                                </c:if>>
                                Default
                            </option>

                            <option value="price_low_to_high"
                                <c:if test="${sortBy == 'price_low_to_high'}">
                                    selected
                                </c:if>>
                                Price: Low to High
                            </option>

                            <option value="price_high_to_low"
                                <c:if test="${sortBy == 'price_high_to_low'}">
                                    selected
                                </c:if>>
                                Price: High to Low
                            </option>

                            <option value="newest"
                                <c:if test="${sortBy == 'newest'}">
                                    selected
                                </c:if>>
                                Newest First
                            </option>

                        </select>

                    </div>


                    <!-- Apply Filters Button -->

                    <button type="submit"
                            class="apply-filter-button">

                        Apply Filters

                    </button>

                </form>

            </aside>


            <!-- =================================
                 PRODUCTS SECTION
            ================================== -->

            <section class="products-content">


                <!-- Products Toolbar -->

                <div class="products-toolbar">

                    <p>
                        Showing
                        <strong>${totalProducts}</strong>
                        products
                    </p>

                </div>


                <!-- Products Grid -->

                <div class="products-grid">

                    <c:choose>

                        <c:when test="${not empty products}">

                            <c:forEach var="product"
                                       items="${products}">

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


                                    <!-- Product Details -->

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

                                <h3>No Products Found</h3>

                                <p>
                                    Try changing your search or filter options.
                                </p>

                            </div>

                        </c:otherwise>

                    </c:choose>

                </div>


                <!-- =================================
                     PAGINATION
                ================================== -->

                <c:if test="${totalPages > 1}">

                    <div class="pagination">

                        <c:if test="${pageNumber > 1}">

                            <a class="pagination-link"
                               href="${pageContext.request.contextPath}/products?pageNumber=${pageNumber - 1}&categoryId=${categoryId}&brand=${brand}&minPrice=${minPrice}&maxPrice=${maxPrice}&size=${size}&keyword=${keyword}&sortBy=${sortBy}">

                                <i class="fa-solid fa-chevron-left"></i>
                                Previous

                            </a>

                        </c:if>


                        <span class="pagination-info">

                            Page ${pageNumber} of ${totalPages}

                        </span>


                        <c:if test="${pageNumber < totalPages}">

                            <a class="pagination-link"
                               href="${pageContext.request.contextPath}/products?pageNumber=${pageNumber + 1}&categoryId=${categoryId}&brand=${brand}&minPrice=${minPrice}&maxPrice=${maxPrice}&size=${size}&keyword=${keyword}&sortBy=${sortBy}">

                                Next
                                <i class="fa-solid fa-chevron-right"></i>

                            </a>

                        </c:if>

                    </div>

                </c:if>


            </section>

        </section>

    </main>


    <!-- Footer -->
    <jsp:include page="/WEB-INF/views/partials/footer.jsp" />


</body>

</html>
