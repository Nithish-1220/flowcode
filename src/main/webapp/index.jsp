<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>JSP - Hello World</title>
</head>
<body>
<h1><%= "Upload Your Java File" %>
</h1>
<br/>

<form action="userjava" method="post" enctype="multipart/form-data">
    <input type="file" placeholder="upload here" accept=".java" name="javaFile">
    <input type="submit" placeholder="upload">
</form>

</body>
</html>