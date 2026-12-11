
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Order Details | StyleStore</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/style.css">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/order-details.css">
</head>

<body>

    <jsp:include page="partials/navbar.jsp" />

    <main class="order-details-container">

        <!-- Page Heading -->
        <div class="order-details-heading">

            <div>
                <h1>Order Details</h1>
                <p>Here are the details of your order.</p>
            </div>

            <a href="${pageContext.request.contextPath}/my-orders"
               class="back-orders-btn">
                Back to My Orders
            </a>

        </div>

        <!-- Order Information -->
        <section class="details-card">

            <h2>Order Information</h2>

            <div class="details-grid">

                <div class="details-item">
                    <span>Order ID</span>
                    <strong>#${order.orderId}</strong>
                </div>

                <div class="details-item">
                    <span>Order Date</span>
                    <strong>
                        <fmt:formatDate value="${order.orderDate}"
                                        pattern="dd MMM yyyy, hh:mm a"/>
                    </strong>
                </div>

                <div class="details-item">
                    <span>Order Status</span>
                    <strong class="order-status">
                        ${order.orderStatus}
                    </strong>
                </div>

                <div class="details-item">
                    <span>Payment Method</span>
                    <strong>${order.paymentMethod}</strong>
                </div>

            </div>

        </section>

        <!-- Ordered Products -->
        <section class="details-card">

            <h2>Ordered Items</h2>

            <c:choose>

                <c:when test="${empty orderDetails}">

                    <p class="no-items">
                        No product details found for this order.
                    </p>

                </c:when>

                <c:otherwise>

                    <div class="ordered-items">

                        <c:forEach var="item" items="${orderDetails}">

                            
<div class="ordered-product">

    <!-- Product Image -->
    <div class="order-product-image">

        <c:choose>
            <c:when test="${not empty item.product.imageUrl}">
                <img
                    src="${pageContext.request.contextPath}${item.product.imageUrl}"
                    alt="<c:out value='${item.product.productName}'/>">
            </c:when>

            <c:otherwise>
                <i class="fa-solid fa-shirt"></i>
            </c:otherwise>
        </c:choose>

    </div>

    <div class="product-information">
                            

                                    <h3>${item.product.productName}</h3>

                                    <p>
                                        Brand: ${item.product.brand}
                                    </p>

                                    <p>
                                        Size: ${item.variant.size}
                                    </p>

                                    <p>
                                        Quantity: ${item.orderItem.quantity}
                                    </p>

                                </div>

                                <div class="product-pricing">

                                    <span>
                                        Unit Price:
                                        ₹<fmt:formatNumber
                                            value="${item.orderItem.price}"
                                            minFractionDigits="2"
                                            maxFractionDigits="2"/>
                                    </span>

                                    <strong>
                                        ₹<fmt:formatNumber
                                            value="${item.lineTotal}"
                                            minFractionDigits="2"
                                            maxFractionDigits="2"/>
                                    </strong>

                                </div>

                            </div>

                        </c:forEach>

                    </div>

                </c:otherwise>

            </c:choose>

            <div class="order-total">

                <span>Total Amount</span>

                <strong>
                    ₹<fmt:formatNumber
                        value="${order.totalAmount}"
                        minFractionDigits="2"
                        maxFractionDigits="2"/>
                </strong>

            </div>

        </section>

        <!-- Delivery Details -->
        <section class="details-card">

            <h2>Delivery Details</h2>

            <div class="delivery-information">

                <strong>${order.shippingAddress}</strong>

                <p>${order.shippingPhone}</p>

                <p>${order.shippingCity}</p>

                <p>
                    ${order.shippingState} -
                    ${order.shippingPincode}
                </p>

                <p>${order.shippingCountry}</p>

            </div>

        </section>

        <!-- Action Button -->
        <div class="order-details-actions">

            <a href="${pageContext.request.contextPath}/products"
               class="continue-shopping-btn">
                Continue Shopping
            </a>

        </div>

    </main>

    <jsp:include page="partials/footer.jsp" />

</body>
</html>
