
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>My Profile | StyleStore</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/style.css">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/profile.css">

    <link rel="stylesheet"
          href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">
</head>

<body>

    <jsp:include page="partials/navbar.jsp" />

    <main class="profile-container">

        <!-- Page Heading -->
        <div class="profile-heading">
            <h1>My Profile</h1>
            <p>View and manage your personal information.</p>
        </div>
        <!-- Success Message -->
<c:if test="${param.success == 'true'}">
    <div class="profile-success-message">
        <i class="fa-solid fa-circle-check"></i>
        Profile updated successfully!
    </div>
</c:if>

<!-- Error Message -->
<c:if test="${not empty errorMessage}">
    <div class="profile-error-message">
        <i class="fa-solid fa-circle-exclamation"></i>
        ${errorMessage}
    </div>
</c:if>

        <!-- Profile Card -->
        <div class="profile-card">

            <div class="profile-card-header">

                <div class="profile-icon">
                    <i class="fa-regular fa-user"></i>
                </div>

                <div>
                    <h2>${user.fullName}</h2>
                    <p>${user.email}</p>
                </div>

            </div>

            <form action="${pageContext.request.contextPath}/update-profile"
                  method="post">

                <h3>Personal Information</h3>

                <div class="profile-form-grid">

                    <div class="profile-form-group">
                        <label>Full Name</label>
                        <input type="text"
                               name="fullName"
                               value="<c:out value='${user.fullName}'/>"
                               required>
                    </div>

                    <div class="profile-form-group">
                        <label>Email Address</label>
                        <input type="email"
                               value="<c:out value='${user.email}'/>"
                               readonly>
                    </div>

                    <div class="profile-form-group">
                        <label>Phone Number</label>
                        <input type="tel"
                               name="phone"
                               value="<c:out value='${user.phone}'/>"
                               required>
                    </div>

                </div>

                <h3 class="address-heading">Address Information</h3>

                <div class="profile-form-grid">

                    <div class="profile-form-group full-width">
                        <label>Address</label>
                        <textarea name="address"
                                  rows="3"
                                  required><c:out value="${user.address}"/></textarea>
                    </div>

                    <div class="profile-form-group">
                        <label>City</label>
                        <input type="text"
                               name="city"
                               value="<c:out value='${user.city}'/>"
                               required>
                    </div>

                    <div class="profile-form-group">
                        <label>State</label>
                        <input type="text"
                               name="state"
                               value="<c:out value='${user.state}'/>"
                               required>
                    </div>

                    <div class="profile-form-group">
                        <label>Country</label>
                        <input type="text"
                               name="country"
                               value="<c:out value='${user.country}'/>"
                               required>
                    </div>

                    <div class="profile-form-group">
                        <label>Pincode</label>
                        <input type="text"
                               name="pincode"
                               value="<c:out value='${user.pincode}'/>"
                               maxlength="6"
                               pattern="[0-9]{6}"
                               required>
                    </div>

                </div>

                <div class="profile-form-actions">

                    <a href="${pageContext.request.contextPath}/home"
                       class="cancel-profile-btn">
                        Cancel
                    </a>

                    <button type="submit" class="save-profile-btn">
                        Save Changes
                    </button>

                </div>

            </form>

        </div>

    </main>

    <jsp:include page="partials/footer.jsp" />

</body>
</html>
