<%@page import="com.giec.pack4.*" %>
<%@page import="java.util.ArrayList" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Insert title here</title>
    <!-- <meta http-equiv="refresh" content="10">  -->
    <style type="text/css">
        #header {width: 100%;height: 30px;background-color: black;}
        #main {width: 100%;height: 20px;background: black;}
        #left {width: 30%;height: 100%;background: black;float: left;}
        #center {width: 40%;height: 100%;background: black;float: left;}
        #right {width: 30%;height: 100%;background: black;float: left;}
        #footer {clear: both;width: 100%;height: 100%;background-color: black;}
        *{user-select: none; -moz-user-select:none;-webkit-user-select: none;-ms-user-select: none;-khtml-user-selece:none;}
    </style>
</head>
<body style="background-color: black">
<%
    int allRecords = 0;    //总的记录数
    int pageIndex;        //当前页面号，用于页面翻转
    if (request.getParameter("pageIndex") == null || request.getParameter("pageIndex").equals("")) {
        pageIndex = 1;
    } else {
        pageIndex = Integer.valueOf(request.getParameter("pageIndex"));
    }

    int totalPage = 1;        //总的页面数，包含查询后的
    ArrayList<UrgentItems> list = null;    //
    UrgentItemsServlet uis = new UrgentItemsServlet();
    allRecords = uis.getTotalCount();
    //totalPage = (allRecords / 26) + 1;
    totalPage = (allRecords / 19) + 1;
    //list = uis.getCurrentPageList(pageIndex, 26) ;

    list = (ArrayList<UrgentItems>) request.getAttribute("urgentItems");


%>
<h2 align="center" style="color:white;line-height:1px;">结构料接收看板</h2>
<div id="main">
    <div id="left">
    </div>
    <div id="center">
    </div>
    <div id="right">
        <tr>
            <td colspan="3">
                <%--<nobr style="color: white;float: right;">总&nbsp;&nbsp;页&nbsp;&nbsp;码:<%=totalPage %>当前页码:<%=pageIndex %></nobr>--%>
                <nobr style="color: white;float: left;"><%=pageIndex %>/<%=totalPage %></nobr>
                <!-- <input type="button" name="prev_page" onclick="turnTopPage()" value="上一页"/>  -->
                <!-- <input type="button" name="next_page" onclick="turnBottomPage()" value="下一页" /> -->
            </td>
        </tr>
        <nobr style="float: right;color: white;height:20px;">&nbsp;&nbsp;:急料&nbsp;&nbsp;</nobr>
        <div style="float: right;width:20px;height:20px;border-radius:50%;background-color:red;"></div>
        <nobr style="float: right;color: white;height:20px;">&nbsp;&nbsp;:超时&nbsp;&nbsp;</nobr>
        <div style="float: right;width:20px;height:20px;border-radius:50%;background-color:yellow;"></div>
        <nobr style="float: right;color: white;height:20px;">&nbsp;&nbsp;:普通&nbsp;&nbsp;</nobr>
        <div style="float: right;width:20px;height:20px;border-radius:50%;background-color:white;"></div>
    </div>
</div>
<div id="footer">
    <form name="searchForm" id="searchForm" action="UrgentItemsServlet" method="get" style="display: none">
        <input type="hidden" name="pageIndex" value="1" id="pageIndex"/>
    </form>

    <table border="1" cellspacing="0px" style="font-family: 宋体;border-collapse:collapse;border-color: white;">
        <tr style="color:white;">
            <th style="width:4%;border-left-style:none;border-top-style:none;">序号</th>
            <th style="width:6%;border-left-style:none;border-top-style:none;">仓管员</th>
            <th style="width:10%;border-left-style:none;border-top-style:none;">物料编码</th>
            <th style="display: none;"></th>
            <th style="width:20%;border-left-style:none;border-top-style:none;">物料描述</th>
            <th style="width:14%;border-left-style:none;border-top-style:none;">送货单号</th>
            <th style="display: none;width:8%;border-left-style:none;border-top-style:none;">供应商</th>
            <th style="width:6%;border-left-style:none;border-top-style:none;">接收数</th>
            <th style="width:12%;border-left-style:none;border-top-style:none;">接收时间</th>
            <th style="width:6%;border-left-style:none;border-top-style:none;">合格数</th>
            <th style="width:6%;border-left-style:none;border-top-style:none;">不合格数</th>
            <th style="width:12%;border-left-style:none;border-top-style:none;">检验时间</th>
            <th style="width:4%;border-left-style:none;border-top-style:none;">承认</th>
        </tr>

        <%
            int count = 0;
            if (!list.isEmpty()) {
                for (UrgentItems ui : list) {
                    count++;
                    String str = ui.getPriority_level();
                    System.out.println("str.toCharArray():    "+str.toCharArray()[0]);
                     if (str.toCharArray()[0]==65)
                        {
        %>
        <tr style="background:black;border-color:white;color:red;">
<%--            <td style="border-left-style:none;border-top-style:none;"><%=count %></td> --%>
            <td style="border-left-style:none;border-top-style:none;"><%=ui.getSeq_num() %></td>
            <td style="border-left-style:none;border-top-style:none;"><%=ui.getWarehouse_keeper() %></td>
            <td style="border-left-style:none;border-top-style:none;"><%=ui.getItem_code() %></td>
<%--            <td><%=ui.getItem_desc() %></td>--%>
            <td style="display: none;">
                <input type="text"/>
            </td><%--隐藏--%>
            <td style="border-left-style:none;border-top-style:none;">
                <input type="text"  readonly value="<%=ui.getItem_desc() %>"
                       style="background:black;color:red;border:none;outline:none;width: 100%;height:20px; font-size:16px;"/>
            </td><!-- 物料名称 -->
<%--            <td style="table-layout:fixed;border-left-style:none;border-top-style:none;width:100%; height:100%;display:block;overflow:hidden;white-space:nowrap;word-break:keep-all;">--%>
<%--                <%=ui.getItem_desc() %>--%>
<%--            </td><!-- 物料名称 -->--%>
            <td style="border-top-style:none;">&emsp;<%=ui.getDelivery_num() %></td>
<%--            <td><%=ui.getVendor_name() %></td>--%>
            <td style="border-left-style:none;border-top-style:none;display: none">
                <input type="text" readonly value="<%=ui.getVendor_name() %>"
                       style="background:black;color:red;border:none;outline:none;width: 100%;height:20px; font-size:16px;"/>
            </td><!-- 供应商 -->
            <td style="border-left-style:none;border-top-style:none;"><%=ui.getReceived_qty() %></td>
            <td style="border-left-style:none;border-top-style:none;"><%=ui.getReceived_date() %></td>
            <td style="border-left-style:none;border-top-style:none;"><%=ui.getAccepted_qty() %></td>
            <td style="border-left-style:none;border-top-style:none;"><%=ui.getRejected_qty() %></td>
            <td style="border-left-style:none;border-top-style:none;"><%=ui.getChecked_date() %></td>
            <td style="border-left-style:none;border-top-style:none;"><%=ui.getItem_status() %></td>
        </tr>
        <%
                    }else if (str.toCharArray()[0]==66)
            {
                %>
        <tr style="background: black;border-color:white;color:yellow;">
<%--            <td style="border-left-style:none;border-top-style:none;"><%=count %></td>--%>
            <td style="border-left-style:none;border-top-style:none;"><%=ui.getSeq_num() %></td>
            <td style="border-left-style:none;border-top-style:none;"><%=ui.getWarehouse_keeper() %></td>
            <td style="border-left-style:none;border-top-style:none;"><%=ui.getItem_code() %></td>
<%--            <td><%=ui.getItem_desc() %></td>--%>
            <td style="display: none;">
                <input type="text"/>
            </td><%--隐藏--%>
            <td style="border-left-style:none;border-top-style:none;">
                <input type="text" readonly value="<%=ui.getItem_desc() %>"
                       style="background: black;color:yellow;border:none;outline:none;width: 100%;height:20px; font-size:16px;"/>
            </td><!-- 物料名称 -->
<%--            <td style="table-layout:fixed;border-left-style:none;border-top-style:none;width:100%; height:100%;display:block;overflow:hidden;white-space:nowrap;word-break:keep-all;">--%>
<%--                <%=ui.getItem_desc() %>--%>
<%--            </td><!-- 物料名称 -->--%>
            <td style="border-top-style:none;">&emsp;<%=ui.getDelivery_num() %></td>
<%--            <td><%=ui.getVendor_name() %></td>--%>
            <td style="display:none;border-left-style:none;border-top-style:none;">
                <input type="text" readonly value="<%=ui.getVendor_name() %>"
                       style="background: black;color:yellow;border:none;outline:none;width: 100%;height:20px; font-size:16px;"/>
            </td><!-- 供应商 -->
            <td style="border-left-style:none;border-top-style:none;"><%=ui.getReceived_qty() %></td>
            <td style="border-left-style:none;border-top-style:none;"><%=ui.getReceived_date() %></td>
            <td style="border-left-style:none;border-top-style:none;"><%=ui.getAccepted_qty() %></td>
            <td style="border-left-style:none;border-top-style:none;"><%=ui.getRejected_qty() %></td>
            <td style="border-left-style:none;border-top-style:none;"><%=ui.getChecked_date() %></td>
            <td style="border-left-style:none;border-top-style:none;"><%=ui.getItem_status() %></td>
        </tr>
        <%
            }else {
                 %>
        <tr style="background: black;border-color:white;color:white">
<%--            <td style="border-left-style:none;border-top-style:none;"><%=count %></td>--%>
            <td style="border-left-style:none;border-top-style:none;"><%=ui.getSeq_num() %></td>
            <td style="border-left-style:none;border-top-style:none;"><%=ui.getWarehouse_keeper() %></td>
            <td style="border-left-style:none;border-top-style:none;"><%=ui.getItem_code() %></td>
<%--            <td><%=ui.getItem_desc() %></td>--%>
            <td style="display: none;">
                <input type="text"/>
            </td><%--隐藏--%>
            <td style="border-left-style:none;border-top-style:none;">
            <input type="text" readonly value="<%=ui.getItem_desc() %>"
                   style="background:black;color:white;border:none;outline:none;width: 100%;height:20px; font-size:16px;"/>
            </td><!-- 物料名称 -->
<%--            <td style="table-layout:fixed;border-left-style:none;border-top-style:none;width:100%; height:100%;display:block;overflow:hidden;white-space:nowrap;word-break:keep-all;">--%>
<%--                <%=ui.getItem_desc() %>--%>
<%--            </td><!-- 物料名称 -->--%>
            <td style="border-top-style:none;">&emsp;<%=ui.getDelivery_num() %></td>
<%--            <td><%=ui.getVendor_name() %></td>--%>
            <td style="display:none;border-left-style:none;border-top-style:none;">
            <input type="text" readonly value="<%=ui.getVendor_name() %>"
                   style="background:black;color:white;border:none;outline:none;width: 100%;height:20px; font-size:16px;"/>
            </td><!-- 供应商 -->
            <td style="border-left-style:none;border-top-style:none;"><%=ui.getReceived_qty() %></td>
            <td style="border-left-style:none;border-top-style:none;"><%=ui.getReceived_date() %></td>
            <td style="border-left-style:none;border-top-style:none;"><%=ui.getAccepted_qty() %></td>
            <td style="border-left-style:none;border-top-style:none;"><%=ui.getRejected_qty() %></td>
            <td style="border-left-style:none;border-top-style:none;"><%=ui.getChecked_date() %></td>
            <td style="border-left-style:none;border-top-style:none;"><%=ui.getItem_status() %></td>
            </tr>
        <%
            }
                }
            }
        %>
    </table>
</div>


</body>
<script type="text/javascript">


    //document.getElementById("pageIndex").value ;
    var pageIndex = <%=pageIndex%>;
    //alert("当前页码："+pageIndex) ;

    var allRecords = <%=allRecords%>;
    var totalPage = <%=totalPage%>;
    console.log(pageIndex);
    /*
    //自动刷新页面
    if(pageIndex < totalPage)
    {
        document.getElementById("pageIndex").value = pageIndex + 1 ;
        document.getElementById("searchForm").submit() ;
    }else{
        document.getElementById("pageIndex").value = 1 ;
        document.getElementById("searchForm").submit() ;
    }
    */
    setInterval(function () {
        if (pageIndex < totalPage) {
            document.getElementById("pageIndex").value = pageIndex + 1;
            document.getElementById("searchForm").submit();
        } else {
            document.getElementById("pageIndex").value = 1;
            document.getElementById("searchForm").submit();
        }
    }, 22*1000);

    //上一页
    function turnTopPage() {
        alert("ok1");
        if (pageIndex == 1) {
            alert("ok2");
            return;
        } else {
            alert("ok3");
            document.getElementById("pageIndex").value = pageIndex - 1;
            document.getElementById("searchForm").submit();
        }
    }

    //下一页
    function turnBottomPage() {
        alert("ok21:" + allRecords);
        alert("ok22:" + totalPage);
        if (pageIndex >= totalPage) {
            alert("ok23");
            document.getElementById("pageIndex").value = 1;
            document.getElementById("searchForm").submit();
            //return ;
        } else {
            alert("ok24");
            document.getElementById("pageIndex").value = pageIndex + 1;
            document.getElementById("searchForm").submit();
            alert("ok25");
        }
    }


</script>
</html>