<%@ page contentType="text/html;charset=UTF-8" %>

<html>
<head>
    <title>Add Room</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<div class="navbar">
    Hotel Management System
</div>

<div class="container">

    <div class="card form-box">

        <h1>Add Room</h1>

        <form method="post"
              action="${pageContext.request.contextPath}/spring/admin/room/add">

            <label>Room Number</label>
            <input type="text"
                   name="roomNumber"
                   required
                   minlength="2"
                   placeholder="Example: 101">

            <label>Room Type</label>
            <select name="roomType" required>
                <option value="">Select Room Type</option>
                <option value="STANDARD">Standard</option>
                <option value="DELUXE">Deluxe</option>
                <option value="SUITE">Suite</option>
            </select>

            <label>Price Per Day</label>
            <input type="number"
                   step="0.01"
                   min="1"
                   name="price"
                   required
                   placeholder="Example: 2500">

            <label>Capacity</label>
            <input type="number"
                   name="capacity"
                   min="1"
                   max="10"
                   required
                   placeholder="Example: 2">

            <label>Status</label>
            <select name="status" required>
                <option value="AVAILABLE">Available</option>
                <option value="MAINTENANCE">Maintenance</option>
            </select>

            <button class="btn"
                    type="submit">
                Save Room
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