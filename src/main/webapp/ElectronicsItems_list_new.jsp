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

    <table id="electronicsTable" border="1" cellspacing="0px"
           style="font-family: 宋体;border-collapse:collapse;border-color: white;">
        <tr style="color:white;">
            <th style="background:black;top:0;position: sticky;width:4%;">序号</th>
            <th style="background:black;top:0;position: sticky;width:6%;">仓管员</th>
            <th style="background:black;top:0;position: sticky;width:10%;cursor: pointer;" onclick="sortTable(2)">
                物料编码
            </th>
            <th style="background:black;top:0;position: sticky;width:16%;">物料描述</th>
            <th style="background:black;top:0;position: sticky;width:10%;cursor: pointer;" onclick="sortTable(4)">
                送货单号
            </th>
            <th style="background:black;top:0;position: sticky;width:8%;">供应商</th>
            <th style="background:black;top:0;position: sticky;width:6%;">接收数</th>
            <th style="background:black;top:0;position: sticky;width:10%;">接收时间</th>
            <th style="background:black;top:0;position: sticky;width:6%;">合格数</th>
            <th style="background:black;top:0;position: sticky;width:6%;">不合格数</th>
            <th style="background:black;top:0;position: sticky;width:10%;">检验时间</th>
            <th style="background:black;top:0;position: sticky;width:4%;">承认</th>
            <th style="background:black;top:0;position: sticky;width:4%;">计划</th>
        </tr>
        <%
            int count = 0;
            if (!list.isEmpty()) {
                for (UrgentItems ui : list) {
                    count++;
                    String str = ui.getPriority_level();
                    if (str.toCharArray()[0]==65)
                    {
        %>
        <tr style="background:black;border-color:white;color:red;">
<%--            <td style="border-left-style:none;border-top-style:none;"><%=count %></td> --%>
            <td style="border-left-style:none;border-top-style:none;cursor: pointer;"
                onclick="selectItem('<%= ui.getItem_code() %>')"><%=ui.getSeq_num() %>
            </td>
            <td style="border-left-style:none;border-top-style:none;"><%=ui.getWarehouse_keeper() %></td>
            <td style="border-left-style:none;border-top-style:none;"><%=ui.getItem_code() %>
            </td>
<%--            <td><%=ui.getItem_desc() %></td>--%>
            <td style="border-left-style:none;border-top-style:none;">
                <input type="text"  readonly value="<%=ui.getItem_desc() %>"
                       style="background:black;color:red;border:none;outline:none;width: 98%;height:20px; font-size:16px;"/>
            </td><!-- 物料名称 -->
<%--            <td style="table-layout:fixed;border-left-style:none;border-top-style:none;width:100%; --%>
<%--                height:100%;display:block;overflow:hidden;white-space:nowrap;word-break:keep-all;">--%>
<%--                <%=ui.getItem_desc() %>--%>
<%--            </td><!-- 物料名称 -->--%>
            <td style="border-top-style:none;cursor: pointer;"
                onclick="selectItem('<%= ui.getItem_code() %>')"><%=ui.getDelivery_num() %>
            </td>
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
            <td style="border-left-style:none;border-top-style:none;"><%=ui.getAttribute4_category() %>
            </td>

        </tr>
        <%
                    }else if (str.toCharArray()[0]==66)
//                    }else if (str.toCharArray()[0]==66 && ui.getWarehouse_keeper().equals("WH31"))
            {
                %>
        <tr style="background: black;border-color:white;color:yellow;">
<%--            <td style="border-left-style:none;border-top-style:none;"><%=count %></td>--%>
            <td style="border-left-style:none;border-top-style:none;cursor: pointer;"
                onclick="selectItem('<%= ui.getItem_code() %>')"><%=ui.getSeq_num() %>
            </td>
            <td style="border-left-style:none;border-top-style:none;"><%=ui.getWarehouse_keeper() %></td>
            <td style="border-left-style:none;border-top-style:none;"><%=ui.getItem_code() %>
            </td>
<%--            <td><%=ui.getItem_desc() %></td>--%>
            <td style="border-left-style:none;border-top-style:none;">
                <input type="text" readonly value="<%=ui.getItem_desc() %>"
                       style="background: black;color:yellow;border:none;outline:none;width: 98%;height:20px; font-size:16px;"/>
            </td><!-- 物料名称 -->
<%--            <td style="table-layout:fixed;border-left-style:none;border-top-style:none;width:100%; height:100%;display:block;overflow:hidden;white-space:nowrap;word-break:keep-all;">--%>
<%--                <%=ui.getItem_desc() %>--%>
<%--            </td><!-- 物料名称 -->--%>
            <td style="border-top-style:none;cursor: pointer;"
                onclick="selectItem('<%= ui.getItem_code() %>')"><%=ui.getDelivery_num() %>
            </td>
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
            <td style="border-left-style:none;border-top-style:none;"><%=ui.getAttribute4_category() %>
            </td>

        </tr>
        <%
            }else{
//            }else if(ui.getWarehouse_keeper().equals("WH31")){
                 %>
        <tr style="background: black;border-color:white;color:white">
<%--            <td style="border-left-style:none;border-top-style:none;"><%=count %></td>--%>
            <td style="border-left-style:none;border-top-style:none;cursor: pointer;"
                onclick="selectItem('<%= ui.getItem_code() %>')"><%=ui.getSeq_num() %>
            </td>
            <td style="border-left-style:none;border-top-style:none;"><%=ui.getWarehouse_keeper() %></td>
            <td style="border-left-style:none;border-top-style:none;"><%=ui.getItem_code() %>
            </td>
<%--            <td><%=ui.getItem_desc() %></td>--%>
            <td style="border-left-style:none;border-top-style:none;">
            <input type="text" readonly value="<%=ui.getItem_desc() %>"
                   style="background:black;color:white;border:none;outline:none;width: 98%;height:20px; font-size:16px;"/>
            </td><!-- 物料名称 -->
<%--            <td style="table-layout:fixed;border-left-style:none;border-top-style:none;width:100%; height:100%;display:block;overflow:hidden;white-space:nowrap;word-break:keep-all;">--%>
<%--                <%=ui.getItem_desc() %>--%>
<%--            </td><!-- 物料名称 -->--%>
            <td style="border-top-style:none;cursor: pointer;"
                onclick="selectItem('<%= ui.getItem_code() %>')"><%=ui.getDelivery_num() %>
            </td>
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
            <td style="border-left-style:none;border-top-style:none;"><%=ui.getAttribute4_category() %>
            </td>

            </tr>
        <%
            }
                }
            }
        %>
    </table>
</div>


</body>
<script>
    let originalOrder = []; // 保存表格的原始顺序
    let currentSortState = 0; // 0: 原始顺序, 1: 升序, 2: 降序
    let lastSortedColumn = -1; // 保存上次排序的列索引

    window.onload = function () {
        const table = document.getElementById("electronicsTable");
        originalOrder = Array.from(table.rows).slice(1); // 保存原始顺序（排除表头）
    };

    function sortTable(columnIndex) {
        const table = document.getElementById("electronicsTable");
        let rows = Array.from(table.rows).slice(1); // 排除表头行

        // 如果点击了不同的列，重置排序状态
        if (lastSortedColumn !== columnIndex) {
            currentSortState = 0;
            lastSortedColumn = columnIndex;
        }

        currentSortState = (currentSortState + 1) % 3; // 循环切换排序状态

        updateArrows(columnIndex); // 更新箭头显示

        if (currentSortState === 0) {
            // 恢复原始顺序
            originalOrder.forEach(row => table.appendChild(row));
        } else {
            const direction = currentSortState === 1 ? "asc" : "desc";

            rows.sort((a, b) => {
                const cellA = a.cells[columnIndex].innerText.toLowerCase();
                const cellB = b.cells[columnIndex].innerText.toLowerCase();

                const isNumber = !isNaN(cellA) && !isNaN(cellB);
                if (isNumber) {
                    return direction === "asc" ? cellA - cellB : cellB - cellA;
                } else {
                    if (cellA < cellB) return direction === "asc" ? -1 : 1;
                    if (cellA > cellB) return direction === "asc" ? 1 : -1;
                    return 0;
                }
            });

            // 将排序后的行重新添加到表格中
            rows.forEach(row => table.appendChild(row));
        }
    }

    function updateArrows(columnIndex) {
        const headers = document.querySelectorAll("#electronicsTable th");

        // 清除所有表头中的箭头
        headers.forEach(header => {
            header.innerHTML = header.innerText.replace(/ ▲| ▼/g, ""); // 移除旧的箭头
        });

        // 在当前排序列添加箭头
        const header = headers[columnIndex];
        if (currentSortState === 1) {
            header.innerHTML += " ▲"; // 升序箭头
        } else if (currentSortState === 2) {
            header.innerHTML += " ▼"; // 降序箭头
        }
    }

    // function selectItem(itemCode) {
    //     console.log("点击的物料编码是: " + itemCode);
    //     // 如果需要进一步处理，可以在这里添加逻辑
    //     const url = "http://192.168.10.71:80/#/selectItem/itemCode=" + encodeURIComponent(itemCode);
    //     window.open(url, "_blank");
    // }
    // 用于存储 B 页面句柄
    let bWindow;

    function selectItem(itemCode) {
        console.log("点击的物料编码是: " + itemCode);

        // 如果 B 页面已经打开，先关闭它
        if (bWindow && !bWindow.closed) {
            bWindow.close();
        }

        // 生成目标 URL
        const url = "http://192.168.10.71:80/#/selectItem/itemCode=" + encodeURIComponent(itemCode);

        // 打开新的 B 页面，并存储窗口对象
        bWindow = window.open(url, "_blank");

        // 如果需要关闭当前页面，调用 window.close()
        if (window.opener) {
            window.close();
        }
    }
</script>
</html>