<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c"
           uri="jakarta.tags.core" %>

<html>
<head>
    <title>Payments</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<div class="navbar">
    Hotel Management System
</div>

<div class="container">

    <div class="card">
        <h1>Payments</h1>
        <p>View generated bills and accept pending payments.</p>
    </div>

    <table>
        <tr>
            <th>Payment ID</th>
            <th>Booking ID</th>
            <th>Customer</th>
            <th>Room Number</th>
            <th>Amount</th>
            <th>Method</th>
            <th>Status</th>
            <th>Action</th>
        </tr>

        <c:forEach items="${payments}" var="payment">
            <tr>
                <td>${payment.paymentId}</td>
                <td>${payment.booking.bookingId}</td>
                <td>${payment.booking.user.fullName}</td>
                <td>${payment.booking.room.roomNumber}</td>
                <td>₹ ${payment.amount}</td>
                <td>${payment.paymentMethod}</td>
                <td>${payment.paymentStatus}</td>

                <td>
                    <c:if test="${payment.paymentStatus eq 'PENDING'}">
                        <a class="btn btn-success"
                           href="${pageContext.request.contextPath}/spring/receptionist/payment/accept?id=${payment.paymentId}">
                            Accept Payment
                        </a>
                    </c:if>

                    <c:if test="${payment.paymentStatus eq 'PAID'}">
                        <span class="success">Paid</span>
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