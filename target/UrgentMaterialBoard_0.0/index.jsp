<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>登录界面</title>
  <!-- 跳过登录直接到看板页面 -->
  <%  response.sendRedirect("/UrgentItemsServlet");  %>
</head>
<body>
<h1 align="center">登录界面</h1>
<hr>
<div align="center">
  <form action="<%=request.getContextPath() %>/user/login" method="post">
    <p>用户名：<input type="text" name="username" /></p>
    <p>密&nbsp;&nbsp;&nbsp;码：<input type="password" name="password" /></p>
    <input type="submit" value="登录" />
  </form>
</div>
</body>
</html>