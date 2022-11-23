<%@ page import="com.giec.pack2.UrgentItem" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>新增急料</title>
</head>
<body>
<h1>新增急料</h1>
<hr>
<form action="<%=request.getContextPath() %>/urgent/add" method="post">
   急料编号：<input type="text" name="urgentid" readonly/><br>
   急料行号：<input type="text" name="linenum" /><br>
   工单号：<input type="text" name="wipname" /><br>
   完成日期：<input type="text" name="wipcompletedate" /><br>
   物料编码：<input type="text" name="itemnum" /><br>
   <input type="submit" value="保存" /><br>

</form>
</body>
</html>