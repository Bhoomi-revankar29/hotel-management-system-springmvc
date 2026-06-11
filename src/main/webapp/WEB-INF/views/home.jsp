<%@ page contentType="text/html;charset=UTF-8" %>

<html>
<head>
    <title>Spring Home</title>
</head>
<body>

<h1>Spring MVC Login Successful</h1>

<h3>
Welcome :
${sessionScope.loggedInUser.fullName}
</h3>

</body>
</html>