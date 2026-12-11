
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Login | StyleStore</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/style.css">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/auth.css">

    <link rel="stylesheet"
          href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css">
</head>

<body>

    <jsp:include page="partials/navbar.jsp" />

    <main class="auth-section">

        <div class="auth-container">

            <div class="auth-card">

                <div class="auth-header">
                    <h1>Welcome Back!</h1>
                    <p>Login to continue shopping with StyleStore.</p>
                </div>

                <!-- Success Message -->
                <c:if test="${not empty successMessage}">
                    <div class="auth-success">
                        <i class="fa-solid fa-circle-check"></i>
                        <span><c:out value="${successMessage}" /></span>
                    </div>
                </c:if>

                <!-- Error Message -->
                <c:if test="${not empty errorMessage}">
                    <div class="auth-error">
                        <i class="fa-solid fa-circle-exclamation"></i>
                        <span><c:out value="${errorMessage}" /></span>
                    </div>
                </c:if>

                <!-- Login Form -->
                <form action="${pageContext.request.contextPath}/login"
                      method="post"
                      class="auth-form">

                    <div class="form-group">
                        <label for="email">Email Address</label>

                        <div class="input-wrapper">
                            <i class="fa-regular fa-envelope"></i>

                            <input type="email"
                                   id="email"
                                   name="email"
                                   placeholder="Enter your email address"
                                   value="<c:out value='${param.email}'/>"
                                   maxlength="150"
                                   required>
                        </div>
                    </div>

                    <div class="form-group">
                        <label for="password">Password</label>

                        <div class="input-wrapper">
                            <i class="fa-solid fa-lock"></i>

                            <input type="password"
                                   id="password"
                                   name="password"
                                   placeholder="Enter your password"
                                   required>
                        </div>
                        <div class="forgot-password-link">
    <a href="${pageContext.request.contextPath}/forgot-password">
        Forgot Password?
    </a>
</div>
                    </div>

                    <button type="submit" class="auth-btn">
                        Login <i class="fa-solid fa-arrow-right"></i>
                    </button>

                </form>

                <div class="auth-footer">
                    <p>
                        Don't have an account?
                        <a href="${pageContext.request.contextPath}/register">
                            Create an account
                        </a>
                    </p>
                </div>

            </div>

        </div>

    </main>

    <jsp:include page="partials/footer.jsp" />

</body>
</html>
