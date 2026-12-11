
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="en">

<head>

    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Checkout | StyleStore</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/style.css">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/checkout.css">

</head>

<body>

    <jsp:include page="/WEB-INF/views/partials/navbar.jsp" />

    <main class="checkout-container">

        <div class="checkout-header">
            <h1>Checkout</h1>
            <p>Complete your delivery details and review your order.</p>
        </div>

        <form action="${pageContext.request.contextPath}/place-order"
              method="post"
              class="checkout-form">

            <div class="checkout-layout">

                <!-- Delivery Details -->
                <section class="checkout-section delivery-section">

                    <h2>Delivery Details</h2>

                    <div class="form-group">
                        <label for="fullName">Full Name</label>

                        <input type="text"
                               id="fullName"
                               name="fullName"
                               value="<c:out value='${user.fullName}'/>"
                               required>
                    </div>

                    <div class="form-row">

                        <div class="form-group">
                            <label for="phone">Phone Number</label>

                            <input type="tel"
                                   id="phone"
                                   name="phone"
                                   value="<c:out value='${user.phone}'/>"
                                   pattern="[0-9]{10}"
                                   maxlength="10"
                                   required>
                        </div>

                        <div class="form-group">
                            <label for="pincode">Pincode</label>

                            <input type="text"
                                   id="pincode"
                                   name="pincode"
                                   value="<c:out value='${user.pincode}'/>"
                                   pattern="[0-9]{6}"
                                   maxlength="6"
                                   required>
                        </div>

                    </div>

                    <div class="form-group">
                        <label for="address">Address</label>

                        <textarea id="address"
                                  name="address"
                                  rows="3"
                                  required><c:out value="${user.address}"/></textarea>
                    </div>

                    <div class="form-row">

                        <div class="form-group">
                            <label for="city">City</label>

                            <input type="text"
                                   id="city"
                                   name="city"
                                   value="<c:out value='${user.city}'/>"
                                   required>
                        </div>

                        <div class="form-group">
                            <label for="state">State</label>

                            <input type="text"
                                   id="state"
                                   name="state"
                                   value="<c:out value='${user.state}'/>"
                                   required>
                        </div>

                    </div>

                    <div class="form-group">
                        <label for="country">Country</label>

                        <input type="text"
                               id="country"
                               name="country"
                               value="<c:out value='${user.country}'/>"
                               required>
                    </div>


                    <!-- Payment Methods -->
                    <div class="payment-section">

                        <h2>Payment Method</h2>

                        <p class="payment-description">
                            Choose your preferred payment method.
                        </p>

                        <div class="payment-options">

                            <!-- Cash on Delivery -->
                            <label class="payment-option">

                                <input type="radio"
                                       name="paymentMethod"
                                       value="COD"
                                       checked
                                       required>

                                <span class="payment-icon">💵</span>

                                <span class="payment-details">
                                    <strong>Cash on Delivery</strong>
                                    <small>Pay when your order arrives.</small>
                                </span>

                            </label>


                            <!-- UPI -->
                            <label class="payment-option">

                                <input type="radio"
                                       name="paymentMethod"
                                       value="UPI">

                                <span class="payment-icon">📱</span>

                                <span class="payment-details">
                                    <strong>UPI</strong>
                                    <small>Google Pay, PhonePe, Paytm and more.</small>
                                </span>

                            </label>


                            <!-- Credit / Debit Card -->
                            <label class="payment-option">

                                <input type="radio"
                                       name="paymentMethod"
                                       value="CARD">

                                <span class="payment-icon">💳</span>

                                <span class="payment-details">
                                    <strong>Credit / Debit Card</strong>
                                    <small>Visa, Mastercard and other cards.</small>
                                </span>

                            </label>


                            <!-- Net Banking -->
                            <label class="payment-option">

                                <input type="radio"
                                       name="paymentMethod"
                                       value="NET_BANKING">

                                <span class="payment-icon">🏦</span>

                                <span class="payment-details">
                                    <strong>Net Banking</strong>
                                    <small>Pay directly through your bank.</small>
                                </span>

                            </label>

                        </div>

                    </div>

                </section>


                <!-- Order Summary -->
                <aside class="checkout-section order-summary">

                    <h2>Order Summary</h2>

                    <div class="checkout-items">

                        <c:forEach var="item" items="${checkoutItems}">

                            <div class="checkout-item">

                                <div class="checkout-item-details">

                                    <h3>
                                        <c:out value="${item.product.productName}"/>
                                    </h3>

                                    <p>
                                        Size:
                                        <c:out value="${item.variant.size}"/>
                                    </p>

                                    <p>
                                        Quantity:
                                        <c:out value="${item.cartItem.quantity}"/>
                                    </p>

                                </div>

                                <div class="checkout-item-price">

                                    ₹<c:out value="${item.lineTotal}"/>

                                </div>

                            </div>

                        </c:forEach>

                    </div>

                    <div class="summary-divider"></div>

                    <div class="summary-row">
                        <span>Subtotal</span>
                        <span>₹<c:out value="${subtotal}"/></span>
                    </div>

                    <div class="summary-row">
                        <span>Delivery</span>
                        <span class="free-delivery">FREE</span>
                    </div>

                    <div class="summary-divider"></div>

                    <div class="summary-row total-row">
                        <strong>Total Amount</strong>
                        <strong>₹<c:out value="${subtotal}"/></strong>
                    </div>

                    <button type="submit" class="place-order-btn">
                        Place Order
                    </button>

                    <a href="${pageContext.request.contextPath}/cart"
                       class="back-to-cart-btn">
                        Back to Cart
                    </a>

                </aside>

            </div>

        </form>

    </main>

    <jsp:include page="/WEB-INF/views/partials/footer.jsp" />

</body>

</html>
