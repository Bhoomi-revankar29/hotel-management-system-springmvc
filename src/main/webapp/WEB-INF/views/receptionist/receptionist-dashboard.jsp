<%@ page contentType="text/html;charset=UTF-8" %>

<html>
<head>
    <title>Receptionist Dashboard</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<div class="navbar">
    Hotel Management System
</div>

<div class="container">

    <div class="card">

        <h1>Receptionist Dashboard</h1>

        <p>
            Welcome,
            <strong>${sessionScope.loggedInUser.fullName}</strong>
        </p>

    </div>

    <div class="grid">

        <div class="card">
            <h2>Customers</h2>
            <p>View registered hotel customers and their details.</p>

            <a class="btn"
               href="${pageContext.request.contextPath}/spring/receptionist/customers">
                View Customers
            </a>
        </div>

        <div class="card">
            <h2>Available Rooms</h2>
            <p>Check rooms currently available for booking.</p>

            <a class="btn btn-secondary"
               href="${pageContext.request.contextPath}/spring/receptionist/available-rooms">
                Available Rooms
            </a>
        </div>

        <div class="card">
            <h2>Bookings</h2>
            <p>Manage bookings, check-in and check-out operations.</p>

            <a class="btn btn-success"
               href="${pageContext.request.contextPath}/spring/receptionist/bookings">
                View Bookings
            </a>
        </div>

        <div class="card">
            <h2>Payments</h2>
            <p>View generated bills and accept pending payments.</p>

            <a class="btn btn-secondary"
               href="${pageContext.request.contextPath}/spring/receptionist/payments">
                View Payments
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