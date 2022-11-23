<%--
  Created by IntelliJ IDEA.
  User: younglu
  Date: 2021/6/22
  Time: 9:16 上午
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>文件上传</title>
</head>
<body>

<form action="upload" method="post" enctype="multipart/form-data">
    <div>
        <h1>文件上传功能</h1>
    </div>
    <div>
        工号：<input name="sno">
    </div>
    <div>
        姓名：<input name="sname">
    </div>
    <div>
        <!-- 上传文件：<input type="file" name="spicture" > hide by huangjunqi 2022/10/20-->
        上传文件：<input type="file" name="spicture" accept=".xls,.xlsx">
    </div>
    <div>
        <input type="submit" value="上传">
    </div>
</form>
</body>
</html>
