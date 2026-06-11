<%@ page contentType="text/html;charset=UTF-8" %>

<html>
<head>
    <title>Edit Room</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<div class="navbar">
    Hotel Management System
</div>

<div class="container">

    <div class="card form-box">

        <h1>Edit Room</h1>

        <form method="post"
              action="${pageContext.request.contextPath}/spring/admin/room/edit">

            <input type="hidden"
                   name="roomId"
                   value="${room.roomId}">

            <label>Room Number</label>
            <input type="text"
                   name="roomNumber"
                   value="${room.roomNumber}"
                   required
                   minlength="2">

            <label>Room Type</label>
            <select name="roomType" required>
                <option value="${room.roomType}">
                    Current: ${room.roomType}
                </option>
                <option value="STANDARD">Standard</option>
                <option value="DELUXE">Deluxe</option>
                <option value="SUITE">Suite</option>
            </select>

            <label>Price Per Day</label>
            <input type="number"
                   step="0.01"
                   min="1"
                   name="price"
                   value="${room.pricePerDay}"
                   required>

            <label>Capacity</label>
            <input type="number"
                   name="capacity"
                   min="1"
                   max="10"
                   value="${room.capacity}"
                   required>

            <label>Status</label>
            <select name="status" required>
                <option value="${room.status}">
                    Current: ${room.status}
                </option>
                <option value="AVAILABLE">Available</option>
                <option value="MAINTENANCE">Maintenance</option>
                <option value="BOOKED">Booked</option>
                <option value="INACTIVE">Inactive</option>
            </select>

            <button class="btn"
                    type="submit">
                Update Room
            </button>

        </form>

        <br>

        <a class="btn btn-secondary"
           href="${pageContext.request.contextPath}/spring/admin/rooms">
            Back To Room List
        </a>

    </div>

</div>

</body>
</html>