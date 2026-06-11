<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c"
           uri="jakarta.tags.core" %>

<html>
<head>
    <title>All Bookings</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<div class="navbar">
    Hotel Management System
</div>

<div class="container">

    <div class="card">
        <h1>All Bookings</h1>
        <p>Manage customer bookings, check-in, check-out and payment generation.</p>
    </div>

    <table>
        <tr>
            <th>Booking ID</th>
            <th>Customer</th>
            <th>Email</th>
            <th>Room Number</th>
            <th>Room Type</th>
            <th>Check-In</th>
            <th>Check-Out</th>
            <th>Total Amount</th>
            <th>Status</th>
            <th>Action</th>
        </tr>

        <c:forEach items="${bookings}" var="booking">
            <tr>
                <td>${booking.bookingId}</td>
                <td>${booking.user.fullName}</td>
                <td>${booking.user.email}</td>
                <td>${booking.room.roomNumber}</td>
                <td>${booking.room.roomType}</td>
                <td>${booking.checkInDate}</td>
                <td>${booking.checkOutDate}</td>
                <td>₹ ${booking.totalAmount}</td>
                <td>${booking.bookingStatus}</td>

                <td>
                    <c:if test="${booking.bookingStatus eq 'CONFIRMED'}">
                        <a class="btn"
                           href="${pageContext.request.contextPath}/spring/receptionist/booking/checkin?id=${booking.bookingId}">
                            Check In
                        </a>
                    </c:if>

                    <c:if test="${booking.bookingStatus eq 'CHECKED_IN'}">
                        <a class="btn btn-success"
                           href="${pageContext.request.contextPath}/spring/receptionist/booking/checkout?id=${booking.bookingId}">
                            Check Out
                        </a>
                    </c:if>

                    <c:if test="${booking.bookingStatus eq 'CHECKED_OUT'}">
                        <a class="btn btn-secondary"
                           href="${pageContext.request.contextPath}/spring/receptionist/payment/generate?bookingId=${booking.bookingId}">
                            Generate Payment
                        </a>
                    </c:if>
                </td>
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