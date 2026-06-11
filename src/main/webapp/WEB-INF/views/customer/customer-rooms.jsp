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
        <p>Select an available room and continue with booking dates.</p>
    </div>

    <table>
        <tr>
            <th>Room Number</th>
            <th>Room Type</th>
            <th>Price Per Day</th>
            <th>Capacity</th>
            <th>Status</th>
            <th>Action</th>
        </tr>

        <c:forEach items="${rooms}" var="room">
            <tr>
                <td>${room.roomNumber}</td>
                <td>${room.roomType}</td>
                <td>₹ ${room.pricePerDay}</td>
                <td>${room.capacity}</td>
                <td>${room.status}</td>

                <td>
                    <a class="btn"
                       href="${pageContext.request.contextPath}/spring/customer/book-room?roomId=${room.roomId}">
                        Book Now
                    </a>
                </td>
            </tr>
        </c:forEach>
    </table>

    <br>

    <a class="btn btn-secondary"
       href="${pageContext.request.contextPath}/spring/customer/dashboard">
        Back To Dashboard
    </a>

</div>

</body>
</html>