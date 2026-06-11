<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<html>
<head>
    <title>Available Rooms</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>

<body>

<div class="navbar">
    Hotel Management System
</div>

<div class="container">

    <div class="card">
        <h1>Available Rooms</h1>
        <p>Rooms currently available for customer booking.</p>
    </div>

    <table>
        <tr>
            <th>ID</th>
            <th>Room Number</th>
            <th>Room Type</th>
            <th>Capacity</th>
            <th>Price Per Day</th>
            <th>Status</th>
        </tr>

        <c:forEach items="${rooms}" var="room">
            <tr>
                <td>${room.roomId}</td>
                <td>${room.roomNumber}</td>
                <td>${room.roomType}</td>
                <td>${room.capacity}</td>
                <td>₹ ${room.pricePerDay}</td>
                <td>${room.status}</td>
            </tr>
        </c:forEach>
    </table>

    <br>

    <a class="btn btn-secondary"
       href="${pageContext.request.contextPath}/spring/receptionist/dashboard">
        Back To Dashboard
    </a>

</div>

</body>

</html>