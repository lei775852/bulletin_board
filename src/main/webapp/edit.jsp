<%@ page import="com.giec.pack2.UrgentItem" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%
	UrgentItem urgentItem = (UrgentItem)request.getAttribute("urgentItem");
%>    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>修改急料</title>
</head>
<body>
<form action="<%=request.getContextPath() %>/urgent/modify" method="post">
	急料编号：<input type="text" name="urgentid" value="<%=urgentItem.getUrgentId()%>" readonly/><br>
	急料行号：<input type="text" name="linenum" value="<%=urgentItem.getLineNum()%>" /><br>
	工单号：<input type="text" name="wipname" value="<%=urgentItem.getWipName()%>" /><br>
	完成日期：<input type="text" name="wipcompletedate" value="<%=urgentItem.getWipCompleteDate() %>" /><br>
	物料编码：<input type="text" name="itemnum" value="<%=urgentItem.getItemNum()%>" /><br>
	物料名称：<input type="text" name="itemdesc" value="<%=urgentItem.getItemDesc() %>" /><br>
	用量：<input type="text" name="perunitqty" value="<%=urgentItem.getPerUnitQty() %>" /><br>
	必须数：<input type="text" name="requiredqty" value="<%=urgentItem.getRequiredQty() %>" /><br>
	已发数：<input type="text" name="releasedqty" value="<%=urgentItem.getReleasedQty() %>" /><br>
	欠料：<input type="text" name="dueoutqty" value="<%=urgentItem.getDueOutQty() %>" /><br>
	待入库数：<input type="text" name="duedelqty" value="<%=urgentItem.getDueDelQty() %>" /><br>
	待检数量：<input type="text" name="dueqcqty" value="<%=urgentItem.getDueQcQty() %>" /><br>
	采购回复：<input type="text" name="prreply" value="<%=urgentItem.getPrReply() %>" /><br>
	产线用量时间：<input type="text" name="productlinetime" value="<%=urgentItem.getProductLineTime() %>" /><br>
	
	<input type="submit" value="修改" /><br>
</form>
</body>
</html>