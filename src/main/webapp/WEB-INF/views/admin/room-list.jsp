<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<html>
<head>
    <title>Room List</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<div class="navbar">
    Hotel Management System
</div>

<div class="container">

    <div class="card">
        <h1>All Rooms</h1>
        <p>Manage all rooms, room status, pricing and availability.</p>

        <a class="btn"
           href="${pageContext.request.contextPath}/spring/admin/room/add">
            Add New Room
        </a>
    </div>

    <table>
        <tr>
            <th>ID</th>
            <th>Room Number</th>
            <th>Room Type</th>
            <th>Price</th>
            <th>Capacity</th>
            <th>Status</th>
            <th>Actions</th>
        </tr>

        <c:forEach items="${rooms}" var="room">
            <tr>
                <td>${room.roomId}</td>
                <td>${room.roomNumber}</td>
                <td>${room.roomType}</td>
                <td>₹ ${room.pricePerDay}</td>
                <td>${room.capacity}</td>
                <td>${room.status}</td>

                <td>
                    <a class="btn btn-secondary"
                       href="${pageContext.request.contextPath}/spring/admin/room/edit?id=${room.roomId}">
                        Edit
                    </a>

                    <a class="btn btn-danger"
                       href="${pageContext.request.contextPath}/spring/admin/room/delete?id=${room.roomId}"
                       onclick="return confirm('Delete this room?');">
                        Delete
                    </a>
                </td>
            </tr>
        </c:forEach>
    </table>

    <br>

    <a class="btn btn-secondary"
       href="${pageContext.request.contextPath}/spring/admin/dashboard">
        Back To Dashboard
    </a>

</div>

</body>
</html>