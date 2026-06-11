<%@ page contentType="text/html;charset=UTF-8" %>

<html>
<head>
    <title>Admin Reports</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<div class="navbar">
    Hotel Management System
</div>

<div class="container">

    <div class="card">
        <h1>Admin Reports Dashboard</h1>
        <p>Overview of rooms, customers, bookings and paid revenue.</p>
    </div>

    <div class="grid">

        <div class="stat-card">
            <h3>Total Rooms</h3>
            <h1>${totalRooms}</h1>
        </div>

        <div class="stat-card">
            <h3>Available Rooms</h3>
            <h1>${availableRooms}</h1>
        </div>

        <div class="stat-card">
            <h3>Booked Rooms</h3>
            <h1>${bookedRooms}</h1>
        </div>

        <div class="stat-card">
            <h3>Total Customers</h3>
            <h1>${totalCustomers}</h1>
        </div>

        <div class="stat-card">
            <h3>Total Bookings</h3>
            <h1>${totalBookings}</h1>
        </div>

        <div class="stat-card">
            <h3>Total Paid Revenue</h3>
            <h1>₹ ${totalPaidRevenue}</h1>
        </div>

    </div>

    <br>

    <a class="btn btn-secondary"
       href="${pageContext.request.contextPath}/spring/admin/dashboard">
        Back To Dashboard
    </a>

</div>

</body>
</html>