<%@ page contentType="text/html;charset=UTF-8" %>

<html>
<head>
    <title>Error</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<div class="navbar">
    Hotel Management System
</div>

<div class="container">

    <div class="card">

        <h2>Something went wrong</h2>

        <p class="error">
            ${errorMessage}
        </p>

        <br>

        <a class="btn"
           href="${pageContext.request.contextPath}/">
            Go To Home
        </a>

    </div>

</div>

</body>
</html>