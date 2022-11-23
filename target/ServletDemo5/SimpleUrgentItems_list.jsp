<%@page import="com.giec.pack5.*"  %>
<%@page import="java.util.ArrayList " %>

<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>仓库急料看板</title>
<!-- <meta http-equiv="refresh" content="10"> -->
</head>
<body>
<%
	int allRecords = 0 ;	//总的记录数
	int pageIndex  ;		//当前页面号，用于页面翻转
	if(request.getParameter("pageIndex1") == null || request.getParameter("pageIndex1").equals("")){
		pageIndex = 1 ;
	} else{
		pageIndex = Integer.valueOf(request.getParameter("pageIndex1")) ;
	}
	
	int totalPage = 1 ;		//总的页面数，包含查询后的
	ArrayList<SimpleUrgentItems> list = new ArrayList<SimpleUrgentItems>() ;	//
	SimpleUrgentItemsList suil1 = new SimpleUrgentItemsList();
	allRecords = suil1.getTotalCount() ;
	totalPage = (allRecords / 26) + 1;
	//list = uis.getCurrentPageList(pageIndex, 26) ;
	
	list = suil1.getList(pageIndex, 26) ;
%>

<div>
	<form name="searchForm" id="searchForm" action="SimpleUrgentItems_list.jsp" method="get">
	    <input type="hidden" name="pageIndex1" value="1" id="pageIndex1" />
	</form>
	
	<table>
		<tr>
			<th>序号</th>
			<th>仓管员</th>
			<th>物料编码</th>
		</tr>
		
		<%
			int count = 0 ;
			if(!list.isEmpty()){
				for(SimpleUrgentItems ui : list){
					count++ ;
				
		%>
		<tr>
			<td><%=count %></td>
			<td><%=ui.getWarehouse_keeper() %></td>
			<td><%=ui.getItem_code() %></td>
		</tr>
		<%
				}
			}
		%>
		
		<tr>
			<td colspan="3">
				总&nbsp;&nbsp;页&nbsp;&nbsp;码:<%=totalPage %>
				当前页码:<%=pageIndex %>
				<input type="button" name="prev_page" onclick="turnTopPage()" value="上一页"/>
				<input type="button" name="next_page" onclick="turnBottomPage()" value="下一页" />
				</td>
		</tr>
	</table>
</div>

</body>

<script type="text/javascript">
	
	
    //document.getElementById("pageIndex").value ;
	var pageIndex = <%=pageIndex%> ;
	//alert("当前页码："+pageIndex) ;
	
	var allRecords = <%=allRecords%> ;
	var totalPage = <%=totalPage%> ;
	console.log(pageIndex);
	//自动刷新页面
	/*--hide by giec_hdl 2022/10/22
	if(pageIndex < totalPage)
	{
		document.getElementById("pageIndex1").value = pageIndex + 1 ;
		document.getElementById("searchForm").submit() ;
	}else{
		document.getElementById("pageIndex1").value = 1 ;
		document.getElementById("searchForm").submit() ;
	}
	--hide end 2022/10/22
	
	*/
	/*
	 setInterval(function (){ 
         alert("Hello"); 
         }, 10000);
	*/
	setInterval(function (){ 
        //alert("Hello"); 
        if(pageIndex < totalPage)
		{
			document.getElementById("pageIndex1").value = pageIndex + 1 ;
			document.getElementById("searchForm").submit() ;
		}else{
			document.getElementById("pageIndex1").value = 1 ;
			document.getElementById("searchForm").submit() ;
		}
        }, 20000);
	//上一页
	function turnTopPage(){
		alert("ok1");
		if(pageIndex == 1){
			alert("ok2");
			return ;
		}else{
			alert("ok3");
			document.getElementById("pageIndex1").value = pageIndex - 1 ;
			document.getElementById("searchForm").submit();
		}
	}
	//下一页
	function turnBottomPage(){
		alert("ok21:"+allRecords);
		alert("ok22:"+totalPage);
		if(pageIndex >= totalPage){
			alert("ok23");
			document.getElementById("pageIndex1").value = 1 ;
			document.getElementById("searchForm").submit() ;
			//return ;
		}else{
			alert("ok24");
			document.getElementById("pageIndex1").value = pageIndex + 1 ;
			document.getElementById("searchForm").submit();
			alert("ok25");
		}
	}
	
	
	
	
	
	
</script>
</html>