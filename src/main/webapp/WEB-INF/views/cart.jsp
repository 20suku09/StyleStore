
<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8"%>

<%@ page import="java.util.List" %>
<%@ page import="java.util.Map" %>
<%@ page import="com.stylestore.model.CartItem" %>
<%@ page import="com.stylestore.model.ProductVariant" %>
<%@ page import="com.stylestore.model.Product" %>

<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

<!DOCTYPE html>
<html lang="en">

<head>

    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>My Shopping Cart | StyleStore</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/style.css">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/cart.css">

</head>

<body>

    <jsp:include page="/WEB-INF/views/partials/navbar.jsp" />

    <main class="cart-container">

        <div class="cart-heading">
            <h1>My Shopping Cart</h1>
            <p>Review your selected fashion items before checkout.</p>
        </div>

        <c:if test="${not empty successMessage}">
            <div class="alert success-alert">
                <c:out value="${successMessage}" />
            </div>
        </c:if>

        <c:if test="${not empty errorMessage}">
            <div class="alert error-alert">
                <c:out value="${errorMessage}" />
            </div>
        </c:if>

        <c:choose>

            <c:when test="${empty cartItems}">

                <div class="empty-cart">

                    <div class="empty-cart-icon">🛍️</div>

                    <h2>Your cart is empty</h2>

                    <p>You haven't added any products to your cart yet.</p>

                    <a href="${pageContext.request.contextPath}/products"
                       class="shop-btn">
                        Continue Shopping
                    </a>

                </div>

            </c:when>

            <c:otherwise>

                <div class="cart-layout">

                    <section class="cart-products">

                        <div class="cart-section-heading">

                            <h2>Cart Items</h2>

                            <span>
                                ${cartItemCount} item(s)
                            </span>

                        </div>

                        <c:forEach var="item" items="${cartItems}">

                            <div class="cart-item">

                                <!-- Product Image -->
<div class="product-placeholder">

    <c:choose>
        <c:when test="${not empty item.product.imageUrl}">
            <img
                src="${pageContext.request.contextPath}${item.product.imageUrl}"
                alt="<c:out value='${item.product.productName}'/>">
        </c:when>

        <c:otherwise>
            <span>Fashion</span>
        </c:otherwise>
    </c:choose>

</div>

                                <div class="cart-item-details">

                                    <h3>
                                        <c:out value="${item.product.productName}" />
                                    </h3>

                                    <p class="brand">
                                        <c:out value="${item.product.brand}" />
                                    </p>

                                    <p class="size">
                                        Size:
                                        <strong>
                                            <c:out value="${item.variant.size}" />
                                        </strong>
                                    </p>

                                    <p class="price">
                                        ₹<fmt:formatNumber
                                            value="${item.product.price}"
                                            minFractionDigits="2"
                                            maxFractionDigits="2" />
                                    </p>

                                    <div class="cart-actions">

                                        <form action="${pageContext.request.contextPath}/cart"
                                              method="post"
                                              class="quantity-form">

                                            <input type="hidden"
                                                   name="action"
                                                   value="update">

                                            <input type="hidden"
                                                   name="cartItemId"
                                                   value="${item.cartItem.cartItemId}">

                                            <label>Quantity:</label>

                                            <input type="number"
                                                   name="quantity"
                                                   value="${item.cartItem.quantity}"
                                                   min="1"
                                                   max="${item.variant.stock}"
                                                   required>

                                            <button type="submit"
                                                    class="update-btn">
                                                Update
                                            </button>

                                        </form>

                                        <form action="${pageContext.request.contextPath}/cart"
                                              method="post">

                                            <input type="hidden"
                                                   name="action"
                                                   value="remove">

                                            <input type="hidden"
                                                   name="cartItemId"
                                                   value="${item.cartItem.cartItemId}">

                                            <button type="submit"
                                                    class="remove-btn">
                                                Remove
                                            </button>

                                        </form>

                                    </div>

                                </div>

                                <div class="item-total">

                                    <span>Item Total</span>

                                    <strong>
                                        ₹<fmt:formatNumber
                                            value="${item.lineTotal}"
                                            minFractionDigits="2"
                                            maxFractionDigits="2" />
                                    </strong>

                                </div>

                            </div>

                        </c:forEach>

                        <div class="cart-bottom-actions">

                            <a href="${pageContext.request.contextPath}/products"
                               class="continue-btn">
                                ← Continue Shopping
                            </a>

                            <form action="${pageContext.request.contextPath}/cart"
                                  method="post"
                                  onsubmit="return confirm('Are you sure you want to clear your cart?');">

                                <input type="hidden"
                                       name="action"
                                       value="clear">

                                <button type="submit" class="clear-btn">
                                    Clear Cart
                                </button>

                            </form>

                        </div>

                    </section>

                    <aside class="cart-summary">

                        <h2>Order Summary</h2>

                        <div class="summary-row">

                            <span>Subtotal</span>

                            <strong>
                                ₹<fmt:formatNumber
                                    value="${subtotal}"
                                    minFractionDigits="2"
                                    maxFractionDigits="2" />
                            </strong>

                        </div>

                        <div class="summary-row">

                            <span>Delivery</span>

                            <strong>Calculated at checkout</strong>

                        </div>

                        <div class="summary-divider"></div>

                        <div class="summary-total">

                            <span>Estimated Total</span>

                            <strong>
                                ₹<fmt:formatNumber
                                    value="${subtotal}"
                                    minFractionDigits="2"
                                    maxFractionDigits="2" />
                            </strong>

                        </div>

                        <!-- Connected to CheckoutServlet -->
                        <a href="${pageContext.request.contextPath}/checkout"
                           class="checkout-btn">

                            Proceed to Checkout

                        </a>

                    </aside>

                </div>

            </c:otherwise>

        </c:choose>

    </main>

    <jsp:include page="/WEB-INF/views/partials/footer.jsp" />

</body>

</html>
