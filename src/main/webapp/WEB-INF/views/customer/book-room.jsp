<%@ page contentType="text/html;charset=UTF-8" %>

<html>
<head>
    <title>Book Room</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<div class="navbar">
    Hotel Management System
</div>

<div class="container">

    <div class="card form-box">

        <h1>Book Room</h1>

        <p class="error">
            ${error}
        </p>

        <div class="card">
            <h3>Room Details</h3>

            <p>
                <strong>Room Number:</strong>
                ${room.roomNumber}
            </p>

            <p>
                <strong>Room Type:</strong>
                ${room.roomType}
            </p>

            <p>
                <strong>Price Per Day:</strong>
                ₹ ${room.pricePerDay}
            </p>
        </div>

        <form method="post"
              action="${pageContext.request.contextPath}/spring/customer/book-room">

            <input type="hidden"
                   name="roomId"
                   value="${room.roomId}">

            <label>Check-In Date</label>
            <input type="date"
                   name="checkInDate"
                   required>

            <label>Check-Out Date</label>
            <input type="date"
                   name="checkOutDate"
                   required>

            <button class="btn"
                    type="submit">
                Confirm Booking
            </button>

        </form>

        <br>

        <a class="btn btn-secondary"
           href="${pageContext.request.contextPath}/spring/customer/rooms">
            Back To Rooms
        </a>

    </div>

</div>

</body>
</html>