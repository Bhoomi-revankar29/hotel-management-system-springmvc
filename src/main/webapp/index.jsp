<%@ page contentType="text/html;charset=UTF-8" %>

<html>
<head>
    <title>Hotel Management System</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<div class="navbar">
    Hotel Management System
</div>

<div class="container">

    <div class="card">
        <h1>Welcome to Hotel Management System</h1>

        <p>
            Manage rooms, bookings, customers, receptionist operations and payments in one place.
        </p>

        <br>

        <a class="btn"
           href="${pageContext.request.contextPath}/spring/login">
            Login
        </a>

        <a class="btn btn-secondary"
           href="${pageContext.request.contextPath}/spring/register">
            Register
        </a>
    </div>

</div>

</body>
</html>