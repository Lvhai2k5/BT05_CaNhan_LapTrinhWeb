<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html>
<head>
    <title>Profile</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet"/>
</head>
<body class="container mt-4">

    <h2>Profile</h2>
    <form method="post" action="${pageContext.request.contextPath}/profile" enctype="multipart/form-data">

        <div class="mb-3">
            <label>Username</label>
            <input type="text" name="username" value="${user.username}" class="form-control">
        </div>

        <div class="mb-3">
            <label>Full name</label>
            <input type="text" name="fullname" value="${user.fullname}" class="form-control">
        </div>

        <div class="mb-3">
            <label>Phone</label>
            <input type="text" name="phone" value="${user.phone}" class="form-control">
        </div>

        <div class="mb-3">
            <label>Image</label><br>
            <c:if test="${not empty user.image}">
                <img src="${pageContext.request.contextPath}/${user.image}" 
                     alt="avatar" width="120" class="mb-2"><br>
            </c:if>
            <input type="file" name="image" class="form-control">
        </div>

        <button type="submit" class="btn btn-primary">Update</button>
    </form>

</body>
</html>
