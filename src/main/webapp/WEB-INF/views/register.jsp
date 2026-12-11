```jsp
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Create Account | StyleStore</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/style.css">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/auth.css">
</head>

<body>

    <jsp:include page="/WEB-INF/views/partials/navbar.jsp" />

    <section class="auth-section">
        <div class="auth-container">
            <div class="auth-card">

                <div class="auth-header">
                    <h2>Create Your Account</h2>
                    <p>Join StyleStore and discover your style.</p>
                </div>

                <c:if test="${not empty errorMessage}">
                    <div class="auth-error">
                        <c:out value="${errorMessage}" />
                    </div>
                </c:if>

                <form action="${pageContext.request.contextPath}/register"
                      method="post"
                      class="auth-form">

                    <div class="form-group">
                        <label for="fullName">Full Name</label>
                        <input type="text" id="fullName" name="fullName"
                               value="${param.fullName}"
                               placeholder="Enter your full name" required>
                    </div>

                    <div class="form-group">
                        <label for="email">Email Address</label>
                        <input type="email" id="email" name="email"
                               value="${param.email}"
                               placeholder="Enter your email" required>
                    </div>

                    <div class="form-group">
                        <label for="phone">Phone Number</label>
                        <input type="tel" id="phone" name="phone"
                               value="${param.phone}"
                               placeholder="Enter 10-digit phone number"
                               pattern="[0-9]{10}" maxlength="10" required>
                    </div>

                    <div class="form-group">
                        <label for="password">Password</label>
                        <input type="password" id="password" name="password"
                               placeholder="Create a password"
                               minlength="8" maxlength="128" required>
                    </div>

                    <div class="form-group">
                        <label for="confirmPassword">Confirm Password</label>
                        <input type="password" id="confirmPassword"
                               name="confirmPassword"
                               placeholder="Confirm your password" required>
                    </div>

                    <div class="form-group">
                        <label for="address">Address</label>
                        <textarea id="address" name="address"
                                  placeholder="Enter your full address"
                                  rows="3" required><c:out value="${param.address}"/></textarea>
                    </div>

                    <div class="form-group">
                        <label for="city">City</label>
                        <input type="text" id="city" name="city"
                               value="${param.city}"
                               placeholder="Enter your city" required>
                    </div>

                    <div class="form-group">
                        <label for="state">State</label>
                        <input type="text" id="state" name="state"
                               value="${param.state}"
                               placeholder="Enter your state" required>
                    </div>

                    <div class="form-group">
                        <label for="pincode">Pincode</label>
                        <input type="text" id="pincode" name="pincode"
                               value="${param.pincode}"
                               placeholder="Enter 6-digit pincode"
                               pattern="[0-9]{6}" maxlength="6" required>
                    </div>

                    <div class="form-group">
                        <label for="country">Country</label>
                        <input type="text" id="country" name="country"
                               value="${param.country}"
                               placeholder="Enter your country" required>
                    </div>

                    <button type="submit" class="auth-btn">
                        Create Account
                    </button>

                </form>

                <div class="auth-footer">
                    <p>Already have an account?
                        <a href="${pageContext.request.contextPath}/login">
                            Login
                        </a>
                    </p>
                </div>

            </div>
        </div>
    </section>

    <jsp:include page="/WEB-INF/views/partials/footer.jsp" />

</body>
</html>
```