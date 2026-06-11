<%@ page contentType="text/html;charset=UTF-8" %>

<html>
<head>
    <title>Login</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>

<body>

<div class="navbar">
    Hotel Management System
</div>

<div class="container">

    <div class="card form-box">

        <h2>Login</h2>

        <p class="error">
            ${error}
        </p>

        <form action="${pageContext.request.contextPath}/spring/login"
              method="post">

            <label>Email</label>
            <input type="email"
                   name="email"
                   required
                   placeholder="Enter email">

            <label>Password</label>
            <input type="password"
                   name="password"
                   required
                   minlength="3"
                   placeholder="Enter password">

            <button class="btn"
                    type="submit">
                Login
            </button>

        </form>

        <br>

        <a href="${pageContext.request.contextPath}/spring/register">
            New customer? Register here
        </a>

        <br><br>

        <a href="${pageContext.request.contextPath}/">
            Back to Home
        </a>

    </div>

</div>

</body>
</html>