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
        #header {
            width: 100%;
            height: 30px;
            background-color: black;
        }

        #main {
            width: 100%;
            height: 20px;
            background: black;
        }

        #left {
            width: 30%;
            height: 100%;
            background: black;
            float: left;
        }

        #center {
            width: 40%;
            height: 100%;
            background: black;
            float: left;
        }

        #right {
            width: 30%;
            height: 100%;
            background: black;
            float: left;
        }

        #footer {
            clear: both;
            width: 100%;
            height: 100%;
            background-color: black;
        }

        /**{user-select: none; -moz-user-select:none;-webkit-user-select: none;-ms-user-select: none;-khtml-user-selece:none;}*/
    </style>
</head>
<body style="background-color: black">
<%

    ArrayList<UrgentItems> list = null;    //
    UrgentItemsServlet uis = new UrgentItemsServlet();
    list = (ArrayList<UrgentItems>) request.getAttribute("urgentItems");


%>
<h2 align="center" style="color:white;line-height:1px;">退料看板</h2>
<div id="main">
    <div id="left">
    </div>
    <div id="center">
    </div>
    <div id="right">
        <nobr style="float: right;color: white;height:20px;">&nbsp;&nbsp;:超时&nbsp;&nbsp;</nobr>
        <div style="float: right;width:20px;height:20px;border-radius:50%;background-color:red;"></div>
        <nobr style="float: right;color: white;height:20px;">&nbsp;&nbsp;:普通&nbsp;&nbsp;</nobr>
        <div style="float: right;width:20px;height:20px;border-radius:50%;background-color:white;"></div>
    </div>
</div>

<div id="footer">
    <%--    <form name="searchForm" id="searchForm" action="UrgentItemsServlet" method="get" style="display: none">--%>
    <%--        <input type="hidden" name="pageIndex" value="1" id="pageIndex"/>--%>
    <%--    </form>--%>

    <table id="materialTable" border="1" cellspacing="0px"
           style="font-family: 宋体;border-collapse:collapse;border-color: white;">
        <tr style="color:white;">
            <th style="background:black;top:0;position: sticky;width:4%;">序号</th>
            <th style="background:black;top:0;position: sticky;width:6%;">分类</th>
            <th style="background:black;top:0;position: sticky;width:10%;cursor: pointer;" onclick="sortTable(2)">
                单据号
            </th>
            <th style="background:black;top:0;position: sticky;width:10%;cursor: pointer;" onclick="sortTable(3)">
                物料编码
            </th>
            <th style="background:black;top:0;position: sticky;width:20%;">物料描述</th>
            <th style="background:black;top:0;position: sticky;width:4%;">退料数量</th>
            <th style="background:black;top:0;position: sticky;width:6%;">目标仓库</th>
            <th style="background:black;top:0;position: sticky;width:10%;">单据创建日期</th>
            <%--            <th style="background:black;top:0;position: sticky;width:10%;">检验时间</th>--%>
            <th style="background:black;top:0;position: sticky;width:8%;">状态</th>
            <th style="background:black;top:0;position: sticky;width:12%;">工单号</th>
            <th style="background:black;top:0;position: sticky;width:10%;">计划</th>
        </tr>
        <%
            int count = 0;
            if (!list.isEmpty()) {
                for (UrgentItems ui : list) {
                    count++;
                    if (ui.getCqgz().equals("Y")) {
        %>
        <tr style="background:black;border-color:white;color:red;">
            <td style="border-left-style:none;border-top-style:none;cursor: pointer;"
                onclick="selectItem('<%= ui.getCOL3() %>')"><%=count %>
            </td>
            <td style="border-left-style:none;border-top-style:none;"><%=ui.getCOL1() %>
            </td>
            <td style="border-left-style:none;border-top-style:none;cursor: pointer;"
                onclick="selectItem('<%= ui.getCOL3() %>')"><%=ui.getCOL2() %>
            </td>
            <td style="border-left-style:none;border-top-style:none;"><%=ui.getCOL3() %>
            </td>
            <td style="border-left-style:none;border-top-style:none;">
                <input type="text" readonly value="<%=ui.getCOL4() %>"
                       style="background:black;color:red;border:none;outline:none;width: 98%;height:20px; font-size:16px;"/>
            </td>
            <%--            <td style="border-top-style:none;"><%=ui.getCOL4() %>--%>
            <%--            </td>--%>
            <td style="border-top-style:none;"><%=ui.getCOL5() %>
            </td>
            <td style="border-left-style:none;border-top-style:none;"><%=ui.getCOL6() %>
            </td>
            <td style="border-left-style:none;border-top-style:none;"><%=ui.getCOL7() %>
            </td>
            <%--            <td style="border-left-style:none;border-top-style:none;"><%=ui.getCOL8() %>--%>
            <%--            </td>--%>
            <td style="border-left-style:none;border-top-style:none;"><%=ui.getCOL9() %>
            </td>
            <td style="border-left-style:none;border-top-style:none;">
                <input type="text" readonly value="<%=ui.getCOL10() %>"
                       style="background:black;color:red;border:none;outline:none;width: 98%;height:20px; font-size:16px;"/>
            </td>
            <td style="border-left-style:none;border-top-style:none;"><%=ui.getAttribute4_category() %>

        </tr>
        <%
        } else {
        %>
        <tr style="background:black;border-color:white;color:white;">
            <td style="border-left-style:none;border-top-style:none;cursor: pointer;"
                onclick="selectItem('<%= ui.getCOL3() %>')"><%=count %>
            </td>
            <td style="border-left-style:none;border-top-style:none;"><%=ui.getCOL1() %>
            </td>
            <td style="border-left-style:none;border-top-style:none;cursor: pointer;"
                onclick="selectItem('<%= ui.getCOL3() %>')"><%=ui.getCOL2() %>
            </td>
            <td style="border-left-style:none;border-top-style:none;"><%=ui.getCOL3() %>
            </td>
            <td style="border-left-style:none;border-top-style:none;">
                <input type="text" readonly value="<%=ui.getCOL4() %>"
                       style="background:black;color:white;border:none;outline:none;width: 98%;height:20px; font-size:16px;"/>
            </td>
            <td style="border-top-style:none;"><%=ui.getCOL5() %>
            </td>
            <td style="border-left-style:none;border-top-style:none;"><%=ui.getCOL6() %>
            </td>
            <td style="border-left-style:none;border-top-style:none;"><%=ui.getCOL7() %>
            </td>
            <%--            <td style="border-left-style:none;border-top-style:none;"><%=ui.getCOL8() %>--%>
            <%--            </td>--%>
            <td style="border-left-style:none;border-top-style:none;"><%=ui.getCOL9() %>
            </td>
            <td style="border-left-style:none;border-top-style:none;">
                <input type="text" readonly value="<%=ui.getCOL10() %>"
                       style="background:black;color:white;border:none;outline:none;width: 98%;height:20px; font-size:16px;"/>
            </td>
            <td style="border-left-style:none;border-top-style:none;"><%=ui.getAttribute4_category() %>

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
        const table = document.getElementById("materialTable");
        originalOrder = Array.from(table.rows).slice(1); // 保存原始顺序（排除表头）
    };

    function sortTable(columnIndex) {
        const table = document.getElementById("materialTable");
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
        const headers = document.querySelectorAll("#materialTable th");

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