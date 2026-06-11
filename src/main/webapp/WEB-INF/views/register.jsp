<%@ page contentType="text/html;charset=UTF-8" %>

<html>
<head>
    <title>Register</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>

<body>

<div class="navbar">
    Hotel Management System
</div>

<div class="container">

    <div class="card form-box">

        <h2>Customer Registration</h2>

        <p class="error">
            ${error}
        </p>

        <form action="${pageContext.request.contextPath}/spring/register"
              method="post">

            <label>Full Name</label>
            <input type="text"
                   name="fullName"
                   required>

            <label>Email</label>
            <input type="email"
                   name="email"
                   required>

            <label>Password</label>
            <input type="password"
                   name="password"
                   required>

            <label>Phone</label>
            <input type="text"
                   name="phone"
                   required>

            <button class="btn"
                    type="submit">
                Register
            </button>

        </form>

        <br>

        <a href="${pageContext.request.contextPath}/spring/login">
            Already have an account? Login
        </a>

        <br><br>

        <a href="${pageContext.request.contextPath}/">
            Back to Home
        </a>

    </div>

</div>

</body>
</html>