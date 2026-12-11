
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Forgot Password | StyleStore</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/style.css">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/auth.css">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/forgot-password.css">

    <link rel="stylesheet"
          href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css">
</head>

<body>

    <jsp:include page="partials/navbar.jsp" />

    <main class="auth-section">

        <div class="auth-container">
            <div class="auth-card">

                <div class="auth-header">
                    <h1>Reset Password</h1>
                    <p>Enter your registered email and create a new password.</p>
                </div>

                <form action="#" method="post" class="auth-form">

                    <div class="form-group">
                        <label for="email">Registered Email Address</label>

                        <div class="input-wrapper">
                            <i class="fa-regular fa-envelope"></i>

                            <input type="email"
                                   id="email"
                                   name="email"
                                   placeholder="Enter your registered email"
                                   maxlength="150"
                                   required>
                        </div>
                    </div>

                    <div class="form-group">
                        <label for="newPassword">New Password</label>

                        <div class="input-wrapper">
                            <i class="fa-solid fa-lock"></i>

                            <input type="password"
                                   id="newPassword"
                                   name="newPassword"
                                   placeholder="Enter new password"
                                   minlength="8"
                                   required>
                        </div>
                    </div>

                    <div class="form-group">
                        <label for="confirmPassword">Confirm New Password</label>

                        <div class="input-wrapper">
                            <i class="fa-solid fa-lock"></i>

                            <input type="password"
                                   id="confirmPassword"
                                   name="confirmPassword"
                                   placeholder="Confirm new password"
                                   minlength="8"
                                   required>
                        </div>
                    </div>

                    <button type="submit" class="auth-btn">
                        Reset Password
                        <i class="fa-solid fa-arrow-right"></i>
                    </button>

                </form>

                <div class="auth-footer">
                    <p>
                        Remember your password?
                        <a href="${pageContext.request.contextPath}/login">
                            Back to Login
                        </a>
                    </p>
                </div>

            </div>
        </div>

    </main>

    <jsp:include page="partials/footer.jsp" />

</body>
</html>
