<%@ page contentType="text/html;charset=UTF-8" %>

<html>
<head>
    <title>Admin Dashboard</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<div class="navbar">
    Hotel Management System
</div>

<div class="container">

    <div class="card">

        <h1>Admin Dashboard</h1>

        <p>
            Welcome,
            <strong>${sessionScope.loggedInUser.fullName}</strong>
        </p>

    </div>

    <div class="grid">

        <div class="card">
            <h2>Add Room</h2>
            <p>Create a new hotel room with price, capacity and status.</p>

            <a class="btn"
               href="${pageContext.request.contextPath}/spring/admin/room/add">
                Add Room
            </a>
        </div>

        <div class="card">
            <h2>View Rooms</h2>
            <p>View, edit, activate or deactivate hotel rooms.</p>

            <a class="btn btn-secondary"
               href="${pageContext.request.contextPath}/spring/admin/rooms">
                View Rooms
            </a>
        </div>

        <div class="card">
            <h2>Reports</h2>
            <p>Check total rooms, bookings, customers and paid revenue.</p>

            <a class="btn btn-success"
               href="${pageContext.request.contextPath}/spring/admin/reports">
                View Reports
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