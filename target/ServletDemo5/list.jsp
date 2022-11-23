<%@ page import="java.util.List" %>
<%@ page import="com.giec.pack2.UrgentItem" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>急料列表页面</title>
</head>
<body>
<script type="text/javascript">
  function del(urgentId){
	  alert(urgentId);
	  if(window.confirm("亲，删了不可恢复吆！")){
		  document.location.href = "<%=request.getContextPath()%>/urgent/delete?urgentid="+ urgentId;
	  }
  }
</script>
<h1 align="center">急料列表</h1>
<hr />
<div>
    <input type="text" name="mc_name" value="物控员" />
    <input type="button" name="find_btn1" value="查找" />
</div>
<hr />
<div>
<table border="1">
  <tr>
     <th>序号</th>
     <th>编号</th>
     <th>行号</th>
     <th>工单号</th>
     <th>完成日期</th>
     <th>物料编码</th>
     <th>物料名称</th>
     <th>用量</th>
     <th>必须数</th>
     <th>已发数</th>
     <th>欠料</th>
     <th>待入库数</th>
     <th>待检数量</th>
     <th>采购回复</th>
     <th>产线用料时间</th>
     <th>创建人</th>
     <th><a href="<%=request.getContextPath()%>/add.jsp">新增急料</a></th>
  </tr>
  <% 
  		//从 request 请求域中获取集合
  		List<UrgentItem> urgentList= (List<UrgentItem>)request.getAttribute("urgentList");
  		//循环遍历
  		int i = 0 ;
  		for(UrgentItem urgentItem : urgentList)
  		{
  			//在后台输出
  			//System.out.println(urgentItem.getLineNum()) ;
  			//输出到浏览器
  			//out.write(urgentItem.getLineNum());
  		
  %>
  <tr>
  	<td><%=++i%></td>
  	<td><%=urgentItem.getUrgentId() %></td>
  	<td><%=urgentItem.getLineNum() %></td>
  	<td><%=urgentItem.getWipName() %></td>
  	<td><%=urgentItem.getWipCompleteDate() %></td>
  	<td><%=urgentItem.getItemNum() %></td>
  	<td><%=urgentItem.getItemDesc() %></td>
  	<td><%=urgentItem.getPerUnitQty() %></td>
  	<td><%=urgentItem.getRequiredQty() %></td>
  	<td><%=urgentItem.getReleasedQty() %></td>
  	<td><%=urgentItem.getDueOutQty() %></td>
  	<td><%=urgentItem.getDueDelQty() %></td>
  	<td><%=urgentItem.getDueQcQty() %></td>
  	<td><%=urgentItem.getPrReply() %></td>
  	<td><%=urgentItem.getProductLineTime() %></td>
  	<td><%=urgentItem.getAttribute2() %></td>
  	<td>
  		<a href="javascript:void(0)" onclick="del(<%=urgentItem.getUrgentId()%>)">删除</a>
  		<a href="<%=request.getContextPath()%>/urgent/detail?f=edit&urgentid=<%=urgentItem.getUrgentId()%>">修改</a>
  	</td>
  </tr>
  <% 
  		}
  %>
</table>
</div>
<hr/>
<div >
    每页显示行数：<input type="text" name="pagesize" value="10" />   
</div>

</body>
</html>