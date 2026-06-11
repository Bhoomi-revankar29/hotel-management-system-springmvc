<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<html>
<head>
    <title>Customers</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<div class="navbar">
    Hotel Management System
</div>

<div class="container">

    <div class="card">
        <h1>Customer List</h1>
        <p>View all registered users and customer details.</p>
    </div>

    <table>
        <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Email</th>
            <th>Phone</th>
            <th>Role</th>
        </tr>

        <c:forEach items="${users}" var="user">
            <tr>
                <td>${user.userId}</td>
                <td>${user.fullName}</td>
                <td>${user.email}</td>
                <td>${user.phone}</td>
                <td>${user.role.roleName}</td>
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