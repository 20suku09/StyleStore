
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Order Confirmed | StyleStore</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/style.css">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/order-confirmation.css">
</head>

<body>

    <jsp:include page="partials/navbar.jsp" />

    <main class="confirmation-container">

        <div class="success-icon">✓</div>

        <h1>Order Placed Successfully!</h1>

        <p class="success-message">
            Thank you for shopping with StyleStore.
            Your order has been placed successfully.
        </p>

        <!-- Order Details -->
        <div class="order-card">

            <h2>Order Details</h2>

            <div class="detail-row">
                <span>Order ID</span>
                <strong>#${order.orderId}</strong>
            </div>

            <div class="detail-row">
                <span>Order Date</span>
                <strong>
                    <fmt:formatDate value="${order.orderDate}"
                                    pattern="dd MMM yyyy, hh:mm a"/>
                </strong>
            </div>

            <div class="detail-row">
                <span>Payment Method</span>
                <strong>Cash on Delivery</strong>
            </div>

            <div class="detail-row">
                <span>Order Status</span>
                <strong class="status">${order.orderStatus}</strong>
            </div>

            <div class="detail-row total-row">
                <span>Total Amount</span>
                <strong>
                    ₹<fmt:formatNumber value="${order.totalAmount}"
                                       minFractionDigits="2"
                                       maxFractionDigits="2"/>
                </strong>
            </div>

        </div>

        <!-- Delivery Details -->
        <div class="order-card delivery-card">

            <h2>Delivery Details</h2>

            <div class="delivery-address">

                <strong>${order.shippingAddress}</strong>

                <p>${order.shippingPhone}</p>

                <p>${order.shippingCity}</p>

                <p>${order.shippingState} - ${order.shippingPincode}</p>

                <p>${order.shippingCountry}</p>

            </div>

        </div>

        <!-- Action Buttons -->
        <div class="confirmation-actions">

            <a href="${pageContext.request.contextPath}/products"
               class="continue-btn">
                Continue Shopping
            </a>

            <a href="${pageContext.request.contextPath}/my-orders"
               class="orders-btn">
                View My Orders
            </a>

        </div>

    </main>

    <jsp:include page="partials/footer.jsp" />

</body>
</html>
