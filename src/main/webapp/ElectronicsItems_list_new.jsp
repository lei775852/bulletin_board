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
        /**{user-select: none; -moz-user-select:none;-webkit-user-select: none;-ms-user-select: none;-khtml-user-selece:none;}*/
    </style>
</head>
<body style="background-color: black">
<%

    ArrayList<UrgentItems> list = null;    //
    UrgentItemsServlet uis = new UrgentItemsServlet();
    list = (ArrayList<UrgentItems>) request.getAttribute("urgentItems");


%>
<h2 align="center" style="color:white;line-height:1px;">电子料接收看板</h2>
<div id="main">
    <div id="left">
    </div>
    <div id="center">
    </div>
    <div id="right">
        <nobr style="float: right;color: white;height:20px;">&nbsp;&nbsp;:急料&nbsp;&nbsp;</nobr>
        <div style="float: right;width:20px;height:20px;border-radius:50%;background-color:red;"></div>
        <nobr style="float: right;color: white;height:20px;">&nbsp;&nbsp;:超时&nbsp;&nbsp;</nobr>
        <div style="float: right;width:20px;height:20px;border-radius:50%;background-color:yellow;"></div>
        <nobr style="float: right;color: white;height:20px;">&nbsp;&nbsp;:普通&nbsp;&nbsp;</nobr>
        <div style="float: right;width:20px;height:20px;border-radius:50%;background-color:white;"></div>
    </div>
</div>

<div id="footer">
<%--    <form name="searchForm" id="searchForm" action="UrgentItemsServlet" method="get" style="display: none">--%>
<%--        <input type="hidden" name="pageIndex" value="1" id="pageIndex"/>--%>
<%--    </form>--%>

    <table border="1" cellspacing="0px" style="font-family: 宋体;border-collapse:collapse;border-color: white;">
        <tr style="color:white;">
            <th style="background:black;top:0;position: sticky;width:4%;">序号</th>
            <th style="background:black;top:0;position: sticky;width:6%;">仓管员</th>
            <th style="background:black;top:0;position: sticky;width:10%;">物料编码</th>
            <th style="background:black;top:0;position: sticky;width:16%;">物料描述</th>
            <th style="background:black;top:0;position: sticky;width:10%;">送货单号</th>
            <th style="background:black;top:0;position: sticky;width:8%;">供应商</th>
            <th style="background:black;top:0;position: sticky;width:6%;">接收数</th>
            <th style="background:black;top:0;position: sticky;width:12%;">接收时间</th>
            <th style="background:black;top:0;position: sticky;width:6%;">合格数</th>
            <th style="background:black;top:0;position: sticky;width:6%;">不合格数</th>
            <th style="background:black;top:0;position: sticky;width:12%;">检验时间</th>
            <th style="background:black;top:0;position: sticky;width:4%;">承认</th>
        </tr>

        <%
            int count = 0;
            if (!list.isEmpty()) {
                for (UrgentItems ui : list) {
                    count++;
                    String str = ui.getPriority_level();
                    System.out.println("ui.getWarehouse_keeper():"+ui.getWarehouse_keeper());
                     if (str.toCharArray()[0]==65)
//                     if (str.toCharArray()[0]==65 && ui.getWarehouse_keeper().equals("WH31"))
                        {
        %>
        <tr style="background:black;border-color:white;color:red;">
<%--            <td style="border-left-style:none;border-top-style:none;"><%=count %></td> --%>
            <td style="border-left-style:none;border-top-style:none;"><%=ui.getSeq_num() %></td>
            <td style="border-left-style:none;border-top-style:none;"><%=ui.getWarehouse_keeper() %></td>
            <td style="border-left-style:none;border-top-style:none;"><%=ui.getItem_code() %></td>
<%--            <td><%=ui.getItem_desc() %></td>--%>
            <td style="border-left-style:none;border-top-style:none;">
                <input type="text"  readonly value="<%=ui.getItem_desc() %>"
                       style="background:black;color:red;border:none;outline:none;width: 98%;height:20px; font-size:16px;"/>
            </td><!-- 物料名称 -->
<%--            <td style="table-layout:fixed;border-left-style:none;border-top-style:none;width:100%; --%>
<%--                height:100%;display:block;overflow:hidden;white-space:nowrap;word-break:keep-all;">--%>
<%--                <%=ui.getItem_desc() %>--%>
<%--            </td><!-- 物料名称 -->--%>
            <td style="border-top-style:none;"><%=ui.getDelivery_num() %></td>
<%--            <td><%=ui.getVendor_name() %></td>--%>
            <td style="border-left-style:none;border-top-style:none;">
                <input type="text" readonly value="<%=ui.getVendor_name() %>"
                       style="background:black;color:red;border:none;outline:none;width: 96%;height:20px; font-size:16px;"/>
            </td><!-- 供应商 -->
            <td style="border-top-style:none;"><%=ui.getReceived_qty() %></td>
            <td style="border-left-style:none;border-top-style:none;"><%=ui.getReceived_date() %></td>
            <td style="border-left-style:none;border-top-style:none;"><%=ui.getAccepted_qty() %></td>
            <td style="border-left-style:none;border-top-style:none;"><%=ui.getRejected_qty() %></td>
            <td style="border-left-style:none;border-top-style:none;"><%=ui.getChecked_date() %></td>
            <td style="border-left-style:none;border-top-style:none;"><%=ui.getItem_status() %></td>
        </tr>
        <%
                    }else if (str.toCharArray()[0]==66)
//                    }else if (str.toCharArray()[0]==66 && ui.getWarehouse_keeper().equals("WH31"))
            {
                %>
        <tr style="background: black;border-color:white;color:yellow;">
<%--            <td style="border-left-style:none;border-top-style:none;"><%=count %></td>--%>
            <td style="border-left-style:none;border-top-style:none;"><%=ui.getSeq_num() %></td>
            <td style="border-left-style:none;border-top-style:none;"><%=ui.getWarehouse_keeper() %></td>
            <td style="border-left-style:none;border-top-style:none;"><%=ui.getItem_code() %></td>
<%--            <td><%=ui.getItem_desc() %></td>--%>
            <td style="border-left-style:none;border-top-style:none;">
                <input type="text" readonly value="<%=ui.getItem_desc() %>"
                       style="background: black;color:yellow;border:none;outline:none;width: 98%;height:20px; font-size:16px;"/>
            </td><!-- 物料名称 -->
<%--            <td style="table-layout:fixed;border-left-style:none;border-top-style:none;width:100%; height:100%;display:block;overflow:hidden;white-space:nowrap;word-break:keep-all;">--%>
<%--                <%=ui.getItem_desc() %>--%>
<%--            </td><!-- 物料名称 -->--%>
            <td style="border-top-style:none;"><%=ui.getDelivery_num() %></td>
<%--            <td><%=ui.getVendor_name() %></td>--%>
            <td style="border-left-style:none;border-top-style:none;">
                <input type="text" readonly value="<%=ui.getVendor_name() %>"
                       style="background: black;color:yellow;border:none;outline:none;width: 96%;height:20px; font-size:16px;"/>
            </td><!-- 供应商 -->
            <td style="border-top-style:none;"><%=ui.getReceived_qty() %></td>
            <td style="border-left-style:none;border-top-style:none;"><%=ui.getReceived_date() %></td>
            <td style="border-left-style:none;border-top-style:none;"><%=ui.getAccepted_qty() %></td>
            <td style="border-left-style:none;border-top-style:none;"><%=ui.getRejected_qty() %></td>
            <td style="border-left-style:none;border-top-style:none;"><%=ui.getChecked_date() %></td>
            <td style="border-left-style:none;border-top-style:none;"><%=ui.getItem_status() %></td>
        </tr>
        <%
            }else{
//            }else if(ui.getWarehouse_keeper().equals("WH31")){
                 %>
        <tr style="background: black;border-color:white;color:white">
<%--            <td style="border-left-style:none;border-top-style:none;"><%=count %></td>--%>
            <td style="border-left-style:none;border-top-style:none;"><%=ui.getSeq_num() %></td>
            <td style="border-left-style:none;border-top-style:none;"><%=ui.getWarehouse_keeper() %></td>
            <td style="border-left-style:none;border-top-style:none;"><%=ui.getItem_code() %></td>
<%--            <td><%=ui.getItem_desc() %></td>--%>
            <td style="border-left-style:none;border-top-style:none;">
            <input type="text" readonly value="<%=ui.getItem_desc() %>"
                   style="background:black;color:white;border:none;outline:none;width: 98%;height:20px; font-size:16px;"/>
            </td><!-- 物料名称 -->
<%--            <td style="table-layout:fixed;border-left-style:none;border-top-style:none;width:100%; height:100%;display:block;overflow:hidden;white-space:nowrap;word-break:keep-all;">--%>
<%--                <%=ui.getItem_desc() %>--%>
<%--            </td><!-- 物料名称 -->--%>
            <td style="border-top-style:none;"><%=ui.getDelivery_num() %></td>
<%--            <td><%=ui.getVendor_name() %></td>--%>
            <td style="border-left-style:none;border-top-style:none;">
            <input type="text" readonly value="<%=ui.getVendor_name() %>"
                   style="background:black;color:white;border:none;outline:none;width: 96%;height:20px; font-size:16px;"/>
            </td><!-- 供应商 -->
            <td style="border-top-style:none;"><%=ui.getReceived_qty() %></td>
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
</html>