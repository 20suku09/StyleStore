
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>My Orders | StyleStore</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/style.css">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/my-orders.css">
</head>

<body>

    <jsp:include page="partials/navbar.jsp" />

    <main class="my-orders-container">

        <div class="page-heading">
            <h1>My Orders</h1>
            <p>View and track your previous orders.</p>
        </div>

        <c:choose>

            <c:when test="${empty orders}">

                <div class="empty-orders">
                    <h2>No Orders Yet</h2>
                    <p>You haven't placed any orders yet.</p>

                    <a href="${pageContext.request.contextPath}/products"
                       class="shop-btn">
                        Start Shopping
                    </a>
                </div>

            </c:when>

            <c:otherwise>

                <div class="orders-list">

                    <c:forEach var="order" items="${orders}">

                        <div class="order-card">

                            <div class="order-header">

                                <div>
                                    <span class="order-label">Order ID</span>
                                    <h3>#${order.orderId}</h3>
                                </div>

                                <span class="order-status">
                                    ${order.orderStatus}
                                </span>

</div>

<!-- Ordered Products -->
<div class="ordered-products">

    <c:forEach var="item"
               items="${orderProducts[order.orderId]}">

        <div class="ordered-product">

            <div class="ordered-product-image">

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

            <div class="ordered-product-info">

                <strong>
                    <c:out value="${item.product.productName}"/>
                </strong>

                <span>Size: ${item.variant.size}</span>

                <span>Quantity: ${item.orderItem.quantity}</span>

            </div>

        </div>

    </c:forEach>

</div>

<div class="order-information">


                                <div>
                                    <span>Order Date</span>
                                    <strong>
                                        <fmt:formatDate
                                            value="${order.orderDate}"
                                            pattern="dd MMM yyyy"/>
                                    </strong>
                                </div>

                                <div>
                                    <span>Payment Method</span>
                                    <strong>${order.paymentMethod}</strong>
                                </div>

                                <div>
                                    <span>Total Amount</span>
                                    <strong>
                                        ₹<fmt:formatNumber
                                            value="${order.totalAmount}"
                                            minFractionDigits="2"
                                            maxFractionDigits="2"/>
                                    </strong>
                                </div>

                            </div>

                            <div class="order-footer">

                                <a href="${pageContext.request.contextPath}/order-details?orderId=${order.orderId}"
                                   class="view-order-btn">
                                    View Details
                                </a>

                            </div>

                        </div>

                    </c:forEach>

                </div>

            </c:otherwise>

        </c:choose>

    </main>

    <jsp:include page="partials/footer.jsp" />

</body>
</html>
