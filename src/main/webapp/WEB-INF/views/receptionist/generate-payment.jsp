<%@ page contentType="text/html;charset=UTF-8" %>

<html>
<head>
    <title>Generate Payment</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<div class="navbar">
    Hotel Management System
</div>

<div class="container">

    <div class="card form-box">

        <h1>Generate Payment</h1>

        <form method="post"
              action="${pageContext.request.contextPath}/spring/receptionist/payment/generate">

            <input type="hidden"
                   name="bookingId"
                   value="${bookingId}">

            <label>Payment Method</label>
            <select name="paymentMethod" required>
                <option value="">Select Payment Method</option>
                <option value="CASH">Cash</option>
                <option value="CARD">Card</option>
                <option value="UPI">UPI</option>
            </select>

            <button class="btn btn-success"
                    type="submit">
                Generate Payment
            </button>

        </form>

        <br>

        <a class="btn btn-secondary"
           href="${pageContext.request.contextPath}/spring/receptionist/bookings">
            Back To Bookings
        </a>

    </div>

</div>

</body>
</html>