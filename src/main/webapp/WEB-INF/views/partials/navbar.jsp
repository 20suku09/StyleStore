
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<header class="main-navbar">

    <div class="navbar-container">

        <!-- Brand Logo -->
        <a href="${pageContext.request.contextPath}/home" class="brand-logo">
            STYLE<span>STORE</span>
        </a>

        <!-- Search Bar -->
        <form action="${pageContext.request.contextPath}/products"
              method="get"
              class="navbar-search">

            <input type="text"
                   name="keyword"
                   placeholder="Search for products...">

            <button type="submit">
                <i class="fa-solid fa-magnifying-glass"></i>
            </button>
        </form>

        <!-- Navigation Links -->
        <nav class="navbar-links">
            <a href="${pageContext.request.contextPath}/home">Home</a>
            <a href="${pageContext.request.contextPath}/products">Shop</a>
        </nav>

        <!-- Navbar Actions -->
        <div class="navbar-actions">

            <!-- Shopping Cart -->
            <a href="${pageContext.request.contextPath}/cart"
               class="navbar-icon"
               title="Shopping Cart">
                <i class="fa-solid fa-bag-shopping"></i>
            </a>
<!-- My Account Dropdown -->
<details class="account-dropdown">

    <summary class="navbar-icon account-toggle"
             title="My Account">
        <i class="fa-regular fa-user"></i>
    </summary>

    <div class="account-menu">

        <a href="${pageContext.request.contextPath}/login">Login</a>

        <a href="${pageContext.request.contextPath}/profile">My Profile</a>

        <a href="${pageContext.request.contextPath}/my-orders">My Orders</a>

        <a href="${pageContext.request.contextPath}/logout">Logout</a>

    </div>

</details>

            </div>

        </div>


</header>
