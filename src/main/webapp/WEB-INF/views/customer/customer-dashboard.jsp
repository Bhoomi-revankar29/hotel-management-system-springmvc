<%@ page contentType="text/html;charset=UTF-8" %>

<html>
<head>
    <title>Customer Dashboard</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<div class="navbar">
    Hotel Management System
</div>

<div class="container">

    <div class="card">

        <h1>Customer Dashboard</h1>

        <p>
            Welcome,
            <strong>${sessionScope.loggedInUser.fullName}</strong>
        </p>

    </div>

    <div class="grid">

        <div class="card">
            <h2>Available Rooms</h2>
            <p>Browse available hotel rooms and make a booking.</p>

            <a class="btn"
               href="${pageContext.request.contextPath}/spring/customer/rooms">
                View Rooms
            </a>
        </div>

        <div class="card">
            <h2>My Bookings</h2>
            <p>View your room bookings, check-in dates and booking status.</p>

            <a class="btn btn-secondary"
               href="${pageContext.request.contextPath}/spring/customer/my-bookings">
                My Bookings
            </a>
        </div>

    </div>

    <br>

    <a class="btn btn-danger"
       href="${pageContext.request.contextPath}/spring/logout">
        Logout
    </a>

</div>

</body>
</html>