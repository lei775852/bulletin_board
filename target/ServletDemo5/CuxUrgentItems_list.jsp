<%@ page import="java.util.ArrayList" %>
<%@ page import="com.giec.pack3.CuxUrgentItems" %>
<%@ page import="com.giec.pack3.PageInfo" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>仓库急料看板</title>
<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>"><!-- 调用样式 -->
</head>
<style type="text/css">
  .mytable{
  	width:100%;
  	
  	
  }
  
   
</style>
<body>
<div>
<h1 align="center">仓库急料卡板</h1>
</div>
<div>
<table class="mytable" border=1> 
	<tr>
		<th width="2%">序号</th>
		<th width="3%">仓管员</th>
		<th width="5%">物料编码</th>
		<th width="35%">物料描述</th>
		<th width="7%">送货单号</th>
		<th width="20%">供应商</th>
		<th width="4%">接收数</th>
		<th width="6%">接收时间</th>
		<th width="4%">合格数</th>
		<th width="4%">不合格数</th>
		<th width="6%">检验时间</th>
		<th width="4%">是否承认</th>
		
	</tr>
	<%
		//PageInfo pageinfo = (PageInfo)request.getAttribute("pageInfo") ;
		PageInfo pageinfo = new PageInfo();
		pageinfo =	(PageInfo)request.getAttribute("pageInfo") ;
		//pageinfo.setPageNo(0) ;
		/*System.out.println("获取page_No："+request.getAttribute("page_No")) ;
		String str_page_No = request.getAttribute("page_No").toString() ;
		Integer int_page_No = Integer.valueOf(str_page_No) + 1 ;
		pageinfo.setPageNo(int_page_No) ;
		System.out.println("pageinfo.pageNo:"+pageinfo.getPageNo()) ;
		System.out.println("int_page_No:"+int_page_No) ;*/
		//pageinfo.setPageNo(Integer.valueOf(s_page_No)+1) ;
		PageInfo pageinfo1 = (PageInfo)request.getAttribute("pageInfo1") ;
		String str_total_page = request.getAttribute("last_Page").toString() ;
		int total_page = Integer.valueOf(str_total_page) ;
		if(pageinfo1.getPageNo() >= total_page){
			pageinfo1.setPageNo(1);
		}else{
			pageinfo1.setPageNo(pageinfo1.getPageNo()+1) ;
		}
		
		System.out.println("总页面数:"+total_page) ;
		System.out.println("获取页面:"+pageinfo1.getPageNo()) ;
		ArrayList<CuxUrgentItems> list = pageinfo.getList() ;
		
		int i=0;
		for(CuxUrgentItems cuxUrgentItems : list){
			
		
	%>
	<tr>
		<td align="center"><%=++i %></td>
		<td align="center"><%=cuxUrgentItems.getWarehouse_keeper() %></td>
		<td align="center"><%=cuxUrgentItems.getItem_code() %></td>
		<td align="left" style="width:655px;overflow:hidden;text-overflow:ellipsis;white-space:nowrap;word-break:keep-all;display:block;"><%=cuxUrgentItems.getItem_desc() %></td>
		<td align="center" style="width:100px"><%=cuxUrgentItems.getDelivery_num() %></td>
		<td ><%=cuxUrgentItems.getVendor_name() %></td>
		<td ><%=cuxUrgentItems.getReceived_qty() %></td>
		<td ><%=cuxUrgentItems.getReceived_date() %></td>
		<td ><%=cuxUrgentItems.getAccepted_qty() %></td>
		<td ><%=cuxUrgentItems.getRejected_qty() %></td>
		<td ><%=cuxUrgentItems.getChecked_date() %></td>
		<td ><%=cuxUrgentItems.getItem_status() %></td>
		
	</tr>
	<%
		}
	%>
</table>
</div>
<div>
    <table>
      <tr>
        <!--
        <td><input type="button" id="first_page" value="首页"/></td>
        <td><input type="button" id="previous_page" value="上一页" /></td>
        <td><input type="text" value="当前页码" readonly></td>
        <td><input type="button" id="next_page" value="下一页" /></td>
        <td><input type="button" id="last_page" value="尾页"/></td> 
        -->
         
        <td><a href="<%=request.getContextPath()%>/CuxUrgentItemsServlet?pageNo=<%=request.getAttribute("first_Page")%>">首页</a></td>
        
        <!--  <td><input type="text" value="当前页码:<%=request.getAttribute("current_Page") %>" /></td> -->
        <td>当前页码:<%=request.getAttribute("current_Page") %></td>
        <td>总页数：<%=request.getAttribute("total_Page") %></td>
        <td><a>下一页</a></td>
        
        <td><a href="<%=request.getContextPath()%>/CuxUrgentItemsServlet?pageNo=<%=request.getAttribute("last_Page") %>">尾页</a></td>
      </tr>
      <tr>
        <td><input type="text" value=<%=(pageinfo.getPageNo() +1) %> name="pageNo"></td>
      </tr>
    </table>
</div>
</body>
</html>