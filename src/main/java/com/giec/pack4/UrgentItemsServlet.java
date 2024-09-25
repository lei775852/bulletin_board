package com.giec.pack4;

import com.giec.pack.DbUtil;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

/**
 * Servlet implementation class UrgentItemsServlet
 */
public class UrgentItemsServlet extends HttpServlet /*implements SingleThreadModel*/ {
    private static final long serialVersionUID = 1L;

    /**
     * @see HttpServlet#HttpServlet()
     */
    public UrgentItemsServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

    /**
     * @see HttpServlet#service(HttpServletRequest request, HttpServletResponse response)
     */
    protected synchronized void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // TODO Auto-generated method stub
        String servletPath = request.getServletPath();
        System.out.println("请求路径为：" + servletPath);
        if (servletPath == "/UrgentItemsServlet") {
            doList(request, response, 1);

        }
        if (servletPath == "/UrgentItemsServletNew") {
            doList(request, response, 2);

        }
        if (servletPath == "/ElectronicsItemsServlet") {
            //doList(request,response,3) ;
            doListNew(request, response);
        }
        if (servletPath == "/ElectronicsItemsServletNew") {
            doList(request, response, 4);

        }
        if (servletPath == "/MaterialReturnItemsServletNew") {
            doList(request, response, 5);
        }


    }

    /**
     * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
     */
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // TODO Auto-generated method stub
        response.getWriter().append("Served at: ").append(request.getContextPath());
    }

    /**
     * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
     */
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // TODO Auto-generated method stub
        doGet(request, response);
    }

    //获取总的记录数
    /*private*/
    public int getTotalCount() {
        DbUtil db = new DbUtil();
        Connection conn = null;
        PreparedStatement statement = null;
        ResultSet resultSet = null;
        int totalCount = 0;


        try {
            conn = db.getCon();
            String sql = "select count(*) from apps.Cux_Urgent_Items_V where warehouse_keeper in ('WH31','WH32','WH33','WH34','WH35','WH36','WH37','WH38','WH39','WH40','WH41','WH42')";
            statement = conn.prepareStatement(sql);
            resultSet = statement.executeQuery();
            //这里使用 while 和 if 都可以
            if (resultSet.next()) {
                //代表第一列
                totalCount = resultSet.getInt(1);
            }

        } catch (SQLException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        } finally {

            try {
                db.closed();
                conn.close();
                statement.close();
            } catch (SQLException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }

        }

        return totalCount;
    }

    /*private*/
    public int getTotalCountNew() {
        DbUtil db = new DbUtil();
        Connection conn = null;
        PreparedStatement statement = null;
        ResultSet resultSet = null;
        int totalCount = 0;


        try {
            conn = db.getCon();
            String sql = "select count(*) from apps.Cux_Urgent_Items_V where warehouse_keeper in ('WH21','WH22','WH23','WH24','WH25','WH26','WH27','WH28','WH29')";
            statement = conn.prepareStatement(sql);
            resultSet = statement.executeQuery();
            //这里使用 while 和 if 都可以
            if (resultSet.next()) {
                //代表第一列
                totalCount = resultSet.getInt(1);
            }

        } catch (SQLException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        } finally {

            try {
                db.closed();
                conn.close();
                statement.close();
            } catch (SQLException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }

        }

        return totalCount;
    }

    //获取当前页的信息
    /*private*/
    public ArrayList<UrgentItems> getCurrentPageList(int offset, int pagesize) {
        //连接数据库
        DbUtil db = new DbUtil();
        Connection conn = null;
        PreparedStatement statement = null;
        ResultSet resultset = null;
        ArrayList<UrgentItems> list = new ArrayList<UrgentItems>();


        try {
            conn = db.getCon();
//			String sql = "select *\r "
//					+ "  from (select rownum rn, t1.* from Cux_Urgent_Items_V t1)\r "
//					+ " where 1 = 1\r "
//					+ "   and rn > ?\r "
//					+ "   and rn <= ?"
//                    + "   and warehouse_keeper in ('WH31','WH32','WH33','WH34','WH35','WH36','WH37','WH38','WH39','WH40','WH41','WH42')";
            String sql = "select *  from  " +
                    "(select rownum as rn,t1.* from apps.Cux_Urgent_Items_V t1 where warehouse_keeper in ('WH31','WH32','WH33','WH34','WH35','WH36','WH37','WH38','WH39','WH40','WH41','WH42')) " +
                    "where rn between ? and ?";
            statement = conn.prepareStatement(sql);
            statement.setInt(1, offset);
            statement.setInt(2, pagesize);

            resultset = statement.executeQuery();
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");

            while (resultset.next()) {
                Integer seq_num = resultset.getInt("rn");
                String warehouse_keeper = resultset.getString("warehouse_keeper");
                String priority_level = resultset.getString("priority_level");
                String item_code = resultset.getString("item_code");
                String item_desc = resultset.getString("item_desc");
                String delivery_num = resultset.getString("delivery_num");
                if (delivery_num == null || delivery_num.equals("")) {
                    delivery_num = "";
                }
                String vendor_name = resultset.getString("vendor_name");
                Integer received_qty = resultset.getInt("received_qty");
                //Date received_date = resultset.getDate("received_date") ;
                Date received_date = resultset.getDate("received_date");
                //System.out.println("resultset.getDate(\"received_date\"):"+resultset.getDate("received_date"));
                //System.out.println("resultset.getTime(\"received_date\"):"+resultset.getTime("received_date"));
                //System.out.println("received_date:"+received_date);
                String str_received_date = resultset.getDate("received_date") + " " + resultset.getTime("received_date");
                //System.out.println("str_received_date:"+str_received_date);
                //System.out.println("sub_received_date:"+sdf.format(sdf.parse(str_received_date)));
                Integer accepted_qty = resultset.getInt("accepted_qty");
                Integer rejected_qty = resultset.getInt("rejected_qty");
                Date checked_date = resultset.getDate("checked_date");

                String str_checked_date = resultset.getDate("checked_date") + " " + resultset.getTime("checked_date");
                //System.out.println("str_checked_date:"+str_checked_date);
                if (checked_date == null || checked_date.equals("")) {
                    str_checked_date = "";
                } else {
                    str_checked_date = sdf.format(sdf.parse(str_checked_date));
                }
                //System.out.println("str_checked_date:"+str_checked_date);
                String item_status = resultset.getString("item_status");
                if (item_status == null || item_status.equals("")) {
                    item_status = "否";
                }
//				UrgentItems ui = new UrgentItems(warehouse_keeper,priority_level,item_code,item_desc,delivery_num,
//												 vendor_name,received_qty,received_date,accepted_qty,rejected_qty,
//												 checked_date,item_status);
                UrgentItems ui = new UrgentItems(seq_num, warehouse_keeper, priority_level, item_code, item_desc, delivery_num,
                        vendor_name, received_qty,/*sdf.format(received_date)*/sdf.format(sdf.parse(str_received_date)), accepted_qty, rejected_qty,
                        str_checked_date, item_status, "");
                list.add(ui);
            }


        } catch (SQLException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        } catch (ParseException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        } finally {

            try {
                db.closed();
                conn.close();
                statement.close();
            } catch (SQLException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }

        }

        return list;
    }

    public ArrayList<UrgentItems> getCurrentPageListAll() {
        //连接数据库
        DbUtil db = new DbUtil();
        Connection conn = null;
        PreparedStatement statement = null;
        ResultSet resultset = null;
        ArrayList<UrgentItems> list = new ArrayList<UrgentItems>();
        try {
            conn = db.getCon();
//			String sql = "select * from (select rownum rn, t1.* from apps.Cux_Urgent_Items_V t1 where warehouse_keeper in ('WH31','WH32','WH33','WH34','WH35','WH36','WH37','WH38','WH39','WH40','WH41','WH42'))";
//            String sql = "WITH RankedItems AS (" +
//                    "SELECT distinct t1.*, " +
//                    "       CASE WHEN (cpci.attribute4 LIKE '%RE61-%' AND cpci.attribute4 NOT LIKE '%RE61-P1%') THEN 'RE61' " +
//                    "            WHEN cpci.attribute4 LIKE '%RE61-P1%' THEN 'RE61-P1' " +
//                    "            WHEN cpci.attribute4 LIKE '%RE65%' THEN 'RE65' " +
//                    "            WHEN cpci.attribute4 LIKE '%RE161%' THEN 'RE161' " +
//                    "            ELSE NULL " +
//                    "       END AS attribute4_category, " +
//                    "       CASE WHEN (cpci.attribute4 LIKE '%RE61-%' AND cpci.attribute4 NOT LIKE '%RE61-P1%') THEN 1 " +
//                    "            WHEN cpci.attribute4 LIKE '%RE61-P1%' THEN 2 " +
//                    "            WHEN cpci.attribute4 LIKE '%RE65%' THEN 3 " +
//                    "            WHEN cpci.attribute4 LIKE '%RE161%' THEN 4 " +
//                    "            ELSE NULL " +
//                    "       END AS rank_value " +
//                    "  FROM apps.Cux_Urgent_Items_V t1 " +
//                    "  LEFT JOIN apps.cux_plan_code_info cpci " +
//                    "       ON t1.ITEM_CODE = cpci.segment1 " +
//                    " WHERE warehouse_keeper IN ('WH31','WH32','WH33','WH34','WH35','WH36','WH37','WH38','WH39','WH40','WH41','WH42')) " +
//                    "SELECT * " +
//                    "FROM RankedItems " +
//                    "WHERE rank_value = (SELECT MIN(rank_value) " +
//                    "                    FROM RankedItems ri " +
//                    "                    WHERE ri.ITEM_CODE = RankedItems.ITEM_CODE " +
//                    "                      AND ri.PRIORITY_LEVEL = RankedItems.PRIORITY_LEVEL) " +
//                    "ORDER BY RankedItems.PRIORITY_LEVEL";
            String sql = "WITH RankedItems AS (" +
                    " SELECT distinct t1.*," +
                    "       case when (cpci.attribute4 like '%RE61%' and cpci.attribute4 not like '%P1%') then 'RE61'" +
                    "            when (cpci.attribute4 like '%RE61%' and cpci.attribute4 like '%P1%') then 'RE61-P1'" +
                    "            when cpci.attribute4 like '%RE65%' then 'RE65'" +
                    "            when cpci.attribute4 like '%RE161%' then 'RE161'" +
                    "            else null" +
                    "       end  AS attribute4_category " +
                    "       ,case when (cpci.attribute4 like '%RE61%' and cpci.attribute4 not like '%P1%') then 1" +
                    "             when (cpci.attribute4 like '%RE61%' and cpci.attribute4 like '%P1%') then 2" +
                    "             when cpci.attribute4 like '%RE65%' then 3" +
                    "             when cpci.attribute4 like '%RE161%' then 4" +
                    "             else null" +
                    "       end  AS rank_value" +
                    "  FROM apps.Cux_Urgent_Items_V t1" +
                    "  LEFT JOIN apps.cux_plan_code_info cpci " +
                    "       ON t1.ITEM_CODE = cpci.segment1" +
                    " WHERE warehouse_keeper in ('WH31','WH32','WH33','WH34','WH35','WH36','WH37','WH38','WH39','WH40','WH41','WH42')" +
                    "        )" +
                    " SELECT  *" +
                    " FROM RankedItems" +
                    " WHERE rank_value = (SELECT MIN(rank_value) " +
                    "                    FROM RankedItems ri " +
                    "                    WHERE ri.ITEM_CODE = RankedItems.ITEM_CODE" +
                    "                      AND ri.PRIORITY_LEVEL = RankedItems.PRIORITY_LEVEL)" +
                    " ORDER BY RankedItems.PRIORITY_LEVEL,RankedItems.RECEIVED_DATE";
            statement = conn.prepareStatement(sql);
            resultset = statement.executeQuery();
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
            int i = 1;
            while (resultset.next()) {
                Integer seq_num = i++;
                String warehouse_keeper = resultset.getString("warehouse_keeper");
                String priority_level = resultset.getString("priority_level");
                String item_code = resultset.getString("item_code");
                String item_desc = resultset.getString("item_desc");
                String delivery_num = resultset.getString("delivery_num");
                if (delivery_num == null || delivery_num.equals("")) {
                    delivery_num = "";
                }
                String vendor_name = resultset.getString("vendor_name");
                Integer received_qty = resultset.getInt("received_qty");
                //Date received_date = resultset.getDate("received_date") ;
                Date received_date = resultset.getDate("received_date");
                //System.out.println("resultset.getDate(\"received_date\"):"+resultset.getDate("received_date"));
                //System.out.println("resultset.getTime(\"received_date\"):"+resultset.getTime("received_date"));
                //System.out.println("received_date:"+received_date);
                String str_received_date = resultset.getDate("received_date") + " " + resultset.getTime("received_date");
                //System.out.println("str_received_date:"+str_received_date);
                //System.out.println("sub_received_date:"+sdf.format(sdf.parse(str_received_date)));
                Integer accepted_qty = resultset.getInt("accepted_qty");
                Integer rejected_qty = resultset.getInt("rejected_qty");
                Date checked_date = resultset.getDate("checked_date");

                String str_checked_date = resultset.getDate("checked_date") + " " + resultset.getTime("checked_date");
                //System.out.println("str_checked_date:"+str_checked_date);
                if (checked_date == null || checked_date.equals("")) {
                    str_checked_date = "";
                } else {
                    str_checked_date = sdf.format(sdf.parse(str_checked_date));
                }
                //System.out.println("str_checked_date:"+str_checked_date);
                String item_status = resultset.getString("item_status");
                if (item_status == null || item_status.equals("")) {
                    item_status = "否";
                }
                String attribute4Category = resultset.getString("attribute4_category");
//				UrgentItems ui = new UrgentItems(warehouse_keeper,priority_level,item_code,item_desc,delivery_num,
//												 vendor_name,received_qty,received_date,accepted_qty,rejected_qty,
//												 checked_date,item_status);
                UrgentItems ui = new UrgentItems(seq_num, warehouse_keeper, priority_level, item_code, item_desc, delivery_num,
                        vendor_name, received_qty,/*sdf.format(received_date)*/sdf.format(sdf.parse(str_received_date)), accepted_qty, rejected_qty,
                        str_checked_date, item_status, attribute4Category);
                list.add(ui);
            }


        } catch (SQLException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        } catch (ParseException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        } finally {

            try {
                db.closed();
                conn.close();
                statement.close();
            } catch (SQLException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }

        }

        return list;
    }

    /*private*/
    public ArrayList<UrgentItems> getElectronicsItemsList(int offset, int pagesize) {
        //连接数据库
        DbUtil db = new DbUtil();
        Connection conn = null;
        PreparedStatement statement = null;
        ResultSet resultset = null;
        ArrayList<UrgentItems> list = new ArrayList<UrgentItems>();


        try {
            conn = db.getCon();
//			String sql = "select *\r "
//					+ "  from (select rownum rn, t1.* from Cux_Urgent_Items_V t1)\r "
//					+ " where 1 = 1\r "
//					+ "   and rn > ?\r "
//					+ "   and rn <= ?"
//                    + "   and warehouse_keeper in ('WH21','WH22','WH23','WH24','WH25','WH26','WH27','WH28','WH29')";
            String sql = "select *  from  " +
                    "(select rownum as rn,t1.* from apps.Cux_Urgent_Items_V t1 where warehouse_keeper in ('WH21','WH22','WH23','WH24','WH25','WH26','WH27','WH28','WH29')) " +
                    "where rn between ? and ?";
            statement = conn.prepareStatement(sql);
            statement.setInt(1, offset);
            statement.setInt(2, pagesize);

            resultset = statement.executeQuery();
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");

            while (resultset.next()) {
                Integer seq_num = resultset.getInt("rn");
                String warehouse_keeper = resultset.getString("warehouse_keeper");
                String priority_level = resultset.getString("priority_level");
                String item_code = resultset.getString("item_code");
                String item_desc = resultset.getString("item_desc");
                String delivery_num = resultset.getString("delivery_num");
                if (delivery_num == null || delivery_num.equals("")) {
                    delivery_num = "";
                }
                String vendor_name = resultset.getString("vendor_name");
                Integer received_qty = resultset.getInt("received_qty");
                //Date received_date = resultset.getDate("received_date") ;
                Date received_date = resultset.getDate("received_date");
                //System.out.println("resultset.getDate(\"received_date\"):"+resultset.getDate("received_date"));
                //System.out.println("resultset.getTime(\"received_date\"):"+resultset.getTime("received_date"));
                //System.out.println("received_date:"+received_date);
                String str_received_date = resultset.getDate("received_date") + " " + resultset.getTime("received_date");
                //System.out.println("str_received_date:"+str_received_date);
                //System.out.println("sub_received_date:"+sdf.format(sdf.parse(str_received_date)));
                Integer accepted_qty = resultset.getInt("accepted_qty");
                Integer rejected_qty = resultset.getInt("rejected_qty");
                Date checked_date = resultset.getDate("checked_date");

                String str_checked_date = resultset.getDate("checked_date") + " " + resultset.getTime("checked_date");
                //System.out.println("str_checked_date:"+str_checked_date);
                if (checked_date == null || checked_date.equals("")) {
                    str_checked_date = "";
                } else {
                    str_checked_date = sdf.format(sdf.parse(str_checked_date));
                }
                //System.out.println("str_checked_date:"+str_checked_date);
                String item_status = resultset.getString("item_status");
                if (item_status == null || item_status.equals("")) {
                    item_status = "否";
                }
//				UrgentItems ui = new UrgentItems(warehouse_keeper,priority_level,item_code,item_desc,delivery_num,
//												 vendor_name,received_qty,received_date,accepted_qty,rejected_qty,
//												 checked_date,item_status);
                UrgentItems ui = new UrgentItems(seq_num, warehouse_keeper, priority_level, item_code, item_desc, delivery_num,
                        vendor_name, received_qty,/*sdf.format(received_date)*/sdf.format(sdf.parse(str_received_date)), accepted_qty, rejected_qty,
                        str_checked_date, item_status, "");
                list.add(ui);
            }


        } catch (SQLException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        } catch (ParseException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        } finally {

            try {
                db.closed();
                conn.close();
                statement.close();
            } catch (SQLException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }

        }

        return list;
    }

    public ArrayList<UrgentItems> getElectronicsItemsListAll() {
        //连接数据库
        DbUtil db = new DbUtil();
        Connection conn = null;
        PreparedStatement statement = null;
        ResultSet resultset = null;
        ArrayList<UrgentItems> list = new ArrayList<UrgentItems>();
        try {
            conn = db.getCon();
//			String sql = "select * from (select rownum rn, t1.* from apps.Cux_Urgent_Items_V t1 where warehouse_keeper in ('WH21','WH22','WH23','WH24','WH25','WH26','WH27','WH28','WH29'))";
//            String sql = "WITH RankedItems AS (" +
//                    "SELECT distinct t1.*, " +
//                    "       CASE WHEN (cpci.attribute4 LIKE '%RE61-%' AND cpci.attribute4 NOT LIKE '%RE61-P1%') THEN 'RE61' " +
//                    "            WHEN cpci.attribute4 LIKE '%RE61-P1%' THEN 'RE61-P1' " +
//                    "            WHEN cpci.attribute4 LIKE '%RE65%' THEN 'RE65' " +
//                    "            WHEN cpci.attribute4 LIKE '%RE161%' THEN 'RE161' " +
//                    "            ELSE NULL " +
//                    "       END AS attribute4_category, " +
//                    "       CASE WHEN (cpci.attribute4 LIKE '%RE61-%' AND cpci.attribute4 NOT LIKE '%RE61-P1%') THEN 1 " +
//                    "            WHEN cpci.attribute4 LIKE '%RE61-P1%' THEN 2 " +
//                    "            WHEN cpci.attribute4 LIKE '%RE65%' THEN 3 " +
//                    "            WHEN cpci.attribute4 LIKE '%RE161%' THEN 4 " +
//                    "            ELSE NULL " +
//                    "       END AS rank_value " +
//                    "  FROM apps.Cux_Urgent_Items_V t1 " +
//                    "  LEFT JOIN apps.cux_plan_code_info cpci " +
//                    "       ON t1.ITEM_CODE = cpci.segment1 " +
//                    " WHERE warehouse_keeper IN ('WH21','WH22','WH23','WH24','WH25','WH26','WH27','WH28','WH29')) " +
//                    "SELECT * " +
//                    "FROM RankedItems " +
//                    "WHERE rank_value = (SELECT MIN(rank_value) " +
//                    "                    FROM RankedItems ri " +
//                    "                    WHERE ri.ITEM_CODE = RankedItems.ITEM_CODE " +
//                    "                      AND ri.PRIORITY_LEVEL = RankedItems.PRIORITY_LEVEL) " +
//                    "ORDER BY RankedItems.PRIORITY_LEVEL";
            String sql = "WITH RankedItems AS (" +
                    " SELECT distinct t1.*," +
                    "       case when (cpci.attribute4 like '%RE61%' and cpci.attribute4 not like '%P1%') then 'RE61'" +
                    "            when (cpci.attribute4 like '%RE61%' and cpci.attribute4 like '%P1%') then 'RE61-P1'" +
                    "            when cpci.attribute4 like '%RE65%' then 'RE65'" +
                    "            when cpci.attribute4 like '%RE161%' then 'RE161'" +
                    "            else null" +
                    "       end  AS attribute4_category " +
                    "       ,case when (cpci.attribute4 like '%RE61%' and cpci.attribute4 not like '%P1%') then 1" +
                    "             when (cpci.attribute4 like '%RE61%' and cpci.attribute4 like '%P1%') then 2" +
                    "             when cpci.attribute4 like '%RE65%' then 3" +
                    "             when cpci.attribute4 like '%RE161%' then 4" +
                    "             else null" +
                    "       end  AS rank_value" +
                    "  FROM apps.Cux_Urgent_Items_V t1" +
                    "  LEFT JOIN apps.cux_plan_code_info cpci " +
                    "       ON t1.ITEM_CODE = cpci.segment1" +
                    " WHERE warehouse_keeper in ('WH21','WH22','WH23','WH24','WH25','WH26','WH27','WH28','WH29')" +
                    "        )" +
                    " SELECT  *" +
                    " FROM RankedItems" +
                    " WHERE rank_value = (SELECT MIN(rank_value) " +
                    "                    FROM RankedItems ri " +
                    "                    WHERE ri.ITEM_CODE = RankedItems.ITEM_CODE" +
                    "                      AND ri.PRIORITY_LEVEL = RankedItems.PRIORITY_LEVEL)" +
                    " ORDER BY RankedItems.PRIORITY_LEVEL,RankedItems.RECEIVED_DATE";
            statement = conn.prepareStatement(sql);
            resultset = statement.executeQuery();
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
            int i = 1;
            while (resultset.next()) {
//				if (resultset.getString("warehouse_keeper").equals("WH31")){
                Integer seq_num = i++;
                String warehouse_keeper = resultset.getString("warehouse_keeper");
                String priority_level = resultset.getString("priority_level");
                String item_code = resultset.getString("item_code");
                String item_desc = resultset.getString("item_desc");
                String delivery_num = resultset.getString("delivery_num");
                if (delivery_num == null || delivery_num.equals("")) {
                    delivery_num = "";
                }
                String vendor_name = resultset.getString("vendor_name");
                Integer received_qty = resultset.getInt("received_qty");
                //Date received_date = resultset.getDate("received_date") ;
                Date received_date = resultset.getDate("received_date");
                //System.out.println("resultset.getDate(\"received_date\"):"+resultset.getDate("received_date"));
                //System.out.println("resultset.getTime(\"received_date\"):"+resultset.getTime("received_date"));
                //System.out.println("received_date:"+received_date);
                String str_received_date = resultset.getDate("received_date") + " " + resultset.getTime("received_date");
                //System.out.println("str_received_date:"+str_received_date);
                //System.out.println("sub_received_date:"+sdf.format(sdf.parse(str_received_date)));
                Integer accepted_qty = resultset.getInt("accepted_qty");
                Integer rejected_qty = resultset.getInt("rejected_qty");
                Date checked_date = resultset.getDate("checked_date");

                String str_checked_date = resultset.getDate("checked_date") + " " + resultset.getTime("checked_date");
                //System.out.println("str_checked_date:"+str_checked_date);
                if (checked_date == null || checked_date.equals("")) {
                    str_checked_date = "";
                } else {
                    str_checked_date = sdf.format(sdf.parse(str_checked_date));
                }
                //System.out.println("str_checked_date:"+str_checked_date);
                String item_status = resultset.getString("item_status");
                if (item_status == null || item_status.equals("")) {
                    item_status = "否";
                }
                String attribute4Category = resultset.getString("attribute4_category");

//				UrgentItems ui = new UrgentItems(warehouse_keeper,priority_level,item_code,item_desc,delivery_num,
//												 vendor_name,received_qty,received_date,accepted_qty,rejected_qty,
//												 checked_date,item_status);
                UrgentItems ui = new UrgentItems(seq_num, warehouse_keeper, priority_level, item_code, item_desc, delivery_num,
                        vendor_name, received_qty,/*sdf.format(received_date)*/sdf.format(sdf.parse(str_received_date)), accepted_qty, rejected_qty,
                        str_checked_date, item_status, attribute4Category);
                list.add(ui);
//				}
            }


        } catch (SQLException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        } catch (ParseException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        } finally {

            try {
                db.closed();
                conn.close();
                statement.close();
            } catch (SQLException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }

        }

        return list;
    }

    public ArrayList<UrgentItems> getMaterialReturnItemsListAll() {
        //连接数据库
        DbUtil db = new DbUtil();
        Connection conn = null;
        PreparedStatement statement = null;
        ResultSet resultset = null;
        ArrayList<UrgentItems> list = new ArrayList<UrgentItems>();
        try {
            conn = db.getCon();
//			String sql = "select t.COL1 ," +
//					"       t.COL2 ," +
//					"       t.COL3 ," +
//					"       t.COL4 ," +
//					"       t.COL5 ," +
//					"       t.COL6 ," +
//					"       to_char(t.COL7, 'yyyy/mm/dd hh24:mi:ss') COL7," +
//					"       (case " +
//					"         when t.COL9 = 'CHECK' then to_char(t.COL8, 'yyyy/mm/dd hh24:mi:ss')" +
//					"         else ''" +
//					"       end) COL8," +
//					"       decode(t.COL9,'CHECK','已检验','FENLEI','已分类','PENDING','待定','') COL9," +
//					"       t.COL10 ," +
//					"ceil(sysdate - t.COL7)," +
//					"       (case " +
//					"         when ceil(sysdate - t.COL7) >1 then" +
//					"           'Y'" +
//					"         when ceil(sysdate - t.COL7) <=1 then" +
//					"           'N'" +
//					"         else" +
//					"           'N'" +
//					"         end ) cqgz from apps.cux_material_retrun_dashboard t " +
//					" where 1=1 " +
//					"   and t.COL9 <> 'SUCCEED'" +
//					"   order by (case " +
//					"         when ceil(sysdate - t.COL7) >1 then" +
//					"           'Y'" +
//					"         when ceil(sysdate - t.COL7) <=1 then" +
//					"           'N'" +
//					"         else" +
//					"           'N'" +
//					"         end ) desc";
//            String sql = "WITH RankedItems AS (" +
//                    "     SELECT distinct t.COL1 ," +
//                    "                 t.COL2 ," +
//                    "                 t.COL3 ," +
//                    "                 t.COL4 ," +
//                    "                 t.COL5 ," +
//                    "                 t.COL6 ," +
//                    "                 to_char(t.COL7, 'yyyy/mm/dd hh24:mi:ss') COL7," +
//                    "                 (case " +
//                    "                   when t.COL9 = 'CHECK' then to_char(t.COL8, 'yyyy/mm/dd hh24:mi:ss')" +
//                    "                   else ''" +
//                    "                 end) COL8," +
//                    "                 decode(t.COL9,'CHECK','已检验','FENLEI','已分类','PENDING','待定','') COL9," +
//                    "                 t.COL10 ," +
//                    "          ceil(sysdate - t.COL7)," +
//                    "                 (case " +
//                    "                   when ceil(sysdate - t.COL7) >1 then" +
//                    "                     'Y'" +
//                    "                   when ceil(sysdate - t.COL7) <=1 then" +
//                    "                     'N'" +
//                    "                   else" +
//                    "                     'N'" +
//                    "                   end ) cqgz," +
//                    "                   case when (cpci.attribute4 like '%RE61-%' and cpci.attribute4 not like '%RE61-P1%') then 'RE61'" +
//                    "                        when cpci.attribute4 like '%RE61-P1%' then 'RE61-P1'" +
//                    "                        when cpci.attribute4 like '%RE65%' then 'RE65'" +
//                    "                        when cpci.attribute4 like '%RE161%' then 'RE161'" +
//                    "                        else null" +
//                    "                   end  AS attribute4_category " +
//                    "                   ,case when (cpci.attribute4 like '%RE61-%' and cpci.attribute4 not like '%RE61-P1%') then 1" +
//                    "                         when cpci.attribute4 like '%RE61-P1%' then 2" +
//                    "                         when cpci.attribute4 like '%RE65%' then 3" +
//                    "                         when cpci.attribute4 like '%RE161%' then 4" +
//                    "                         else null" +
//                    "                   end  AS rank_value" +
//                    "                   from apps.cux_material_retrun_dashboard t " +
//                    "                   left join apps.cux_plan_code_info cpci " +
//                    "                         ON t.COL3 = cpci.segment1" +
//                    "           where 1=1 " +
//                    "             and t.COL9 <> 'SUCCEED'" +
//                    "             order by (case " +
//                    "                   when ceil(sysdate - t.COL7) >1 then" +
//                    "                     'Y'" +
//                    "                   when ceil(sysdate - t.COL7) <=1 then" +
//                    "                     'N'" +
//                    "                   else" +
//                    "                     'N'" +
//                    "                   end ) desc)" +
//                    "SELECT  * " +
//                    "FROM RankedItems " +
//                    "WHERE rank_value = (SELECT MIN(rank_value) " +
//                    "                    FROM RankedItems ri " +
//                    "                    WHERE ri.COL3 = RankedItems.COL3)" +
//                    "order by COL7,CQGZ  ";
            String sql = "WITH RankedItems AS " +
                    " (select distinct t.COL1, " +
                    "                  t.COL2, " +
                    "                  t.COL3, " +
                    "                  t.COL4, " +
                    "                  t.COL5, " +
                    "                  t.COL6, " +
                    "                  to_char(t.COL7, 'yyyy/mm/dd hh24:mi:ss') COL7, " +
                    "                  (case " +
                    "                    when t.COL9 = 'CHECK' then " +
                    "                     to_char(t.COL8, 'yyyy/mm/dd hh24:mi:ss') " +
                    "                    else " +
                    "                     '' " +
                    "                  end) COL8, " +
                    "                  decode(t.COL9, " +
                    "                         'CHECK', " +
                    "                         '已检验', " +
                    "                         'FENLEI', " +
                    "                         '已分类', " +
                    "                         'PENDING', " +
                    "                         '待定', " +
                    "                         '') COL9, " +
                    "                  t.COL10, " +
                    "                  ceil(sysdate - t.COL7), " +
                    "                  (case " +
                    "                    when ceil(sysdate - t.COL7) > 1 then " +
                    "                     'Y' " +
                    "                    when ceil(sysdate - t.COL7) <= 1 then " +
                    "                     'N' " +
                    "                    else " +
                    "                     'N' " +
                    "                  end) cqgz, " +
                    "                  case " +
                    "                    when (wdj.attribute4 like '%RE61%' and " +
                    "                         wdj.attribute4 not like '%P1%') then " +
                    "                     'RE61' " +
                    "                    when (wdj.attribute4 like '%RE61%' and wdj.attribute4 like '%P1%') then " +
                    "                     'RE61-P1' " +
                    "                    when wdj.attribute4 like '%RE65%' then " +
                    "                     'RE65' " +
                    "                    when wdj.attribute4 like '%RE161%' then " +
                    "                     'RE161' " +
                    "                    else " +
                    "                     null " +
                    "                  end AS attribute4_category, " +
                    "                  case " +
                    "                    when (wdj.attribute4 like '%RE61%' and " +
                    "                         wdj.attribute4 not like '%P1%') then " +
                    "                     1 " +
                    "                    when (wdj.attribute4 like '%RE61%' and wdj.attribute4 like '%P1%') then " +
                    "                     2 " +
                    "                    when wdj.attribute4 like '%RE65%' then " +
                    "                     3 " +
                    "                    when wdj.attribute4 like '%RE161%' then " +
                    "                     4 " +
                    "                    else " +
                    "                     null " +
                    "                  end AS rank_value " +
                    "    from apps.cux_material_retrun_dashboard t " +
                    "    left join apps.mtl_system_items_b msib " +
                    "      on t.col3 = msib.segment1 " +
                    "     and msib.organization_id = 83 " +
                    "     and MSIB.ITEM_TYPE <> 'PH' " +
                    "   " +
                    "    left join apps.wip_requirement_operations wro " +
                    "      on wro.inventory_item_id = msib.inventory_item_id " +
                    "   " +
                    "    left join apps.wip_discrete_jobs wdj " +
                    "      on wro.wip_entity_id = wdj.wip_entity_id " +
                    "   where 1 = 1 " +
                    "     and (wdj.attribute4 like '%RE61-%' OR wdj.attribute4 like '%RE65-%' OR " +
                    "         wdj.attribute4 like '%RE161-%') " +
                    "         " +
                    "     and t.COL9 <> 'SUCCEED' " +
                    "   order by (case " +
                    "              when ceil(sysdate - t.COL7) > 1 then " +
                    "               'Y' " +
                    "              when ceil(sysdate - t.COL7) <= 1 then " +
                    "               'N' " +
                    "              else " +
                    "               'N' " +
                    "            end) desc) " +
                    " " +
                    "SELECT * " +
                    "  FROM RankedItems " +
                    " WHERE rank_value = (SELECT MIN(rank_value) " +
                    "                       FROM RankedItems ri " +
                    "                      WHERE ri.col3 = RankedItems.COL3) " +
                    " order by COL7, CQGZ ";
            statement = conn.prepareStatement(sql);
            resultset = statement.executeQuery();

            while (resultset.next()) {
                String COL1 = resultset.getString("COL1");
                String COL2 = resultset.getString("COL2");
                String COL3 = resultset.getString("COL3");
                String COL4 = resultset.getString("COL4");
                String COL5 = resultset.getString("COL5");
                String COL6 = resultset.getString("COL6");
                String COL7 = resultset.getString("COL7");
                String COL8 = resultset.getString("COL8");
                String COL9 = resultset.getString("COL9");
                String COL10 = resultset.getString("COL10");
                String cqgz = resultset.getString("cqgz");
                String attribute4Category = resultset.getString("attribute4_category");

                // 如果列值为 null，替换为空字符串
                if (COL1 == null) COL1 = "";
                if (COL2 == null) COL2 = "";
                if (COL3 == null) COL3 = "";
                if (COL4 == null) COL4 = "";
                if (COL5 == null) COL5 = "";
                if (COL6 == null) COL6 = "";
                if (COL7 == null) COL7 = "";
                if (COL8 == null) COL8 = "";
                if (COL9 == null) COL9 = "";
                if (COL10 == null) COL10 = "";
                if (cqgz == null) cqgz = "";
                if (attribute4Category == null) attribute4Category = "";

                UrgentItems ui = new UrgentItems(COL1, COL2, COL3, COL4, COL5, COL6, COL7, COL8, COL9, COL10, cqgz, attribute4Category);
                list.add(ui);
//				}
            }


        } catch (SQLException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                db.closed();
                conn.close();
                statement.close();
            } catch (SQLException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }

        }

        return list;
    }

    //获得当前记录
    public void doList(HttpServletRequest request, HttpServletResponse response, int test) throws ServletException, IOException {

        String page_Index = request.getParameter("pageIndex");
        if (page_Index == null || page_Index.equals("")) {
            page_Index = "1";
        }
        int pageNo = Integer.valueOf(page_Index);
        int offset = (pageNo - 1) * 19;
//		ArrayList<UrgentItems> urgentItems = getCurrentPageList(offset,pageNo*26) ;
        ArrayList<UrgentItems> urgentItems = null;
        if (test == 1) {
            urgentItems = getCurrentPageList(offset, pageNo * 19);
//			request.setAttribute("urgentItems", urgentItems);
        } else if (test == 2) {
            urgentItems = getCurrentPageListAll();
//			request.setAttribute("urgentItems", urgentItems);
        } else if (test == 3) {
//			urgentItems = getElectronicsItemsList(offset, pageNo * 20);
//			request.setAttribute("ElectronicsItemsServlet", urgentItems);
        } else if (test == 4) {
            urgentItems = getElectronicsItemsListAll();
        } else if (test == 5) {
            urgentItems = getMaterialReturnItemsListAll();
        }
        request.setAttribute("urgentItems", urgentItems);


        if (test == 1) {
            request.getRequestDispatcher("/UrgentItems_list.jsp").forward(request, response);
        } else if (test == 2) {
            request.getRequestDispatcher("/UrgentItems_list_new.jsp").forward(request, response);
        } else if (test == 3) {
            request.getRequestDispatcher("/ElectronicsItems_list.jsp").forward(request, response);
        } else if (test == 4) {
            request.getRequestDispatcher("/ElectronicsItems_list_new.jsp").forward(request, response);
        } else if (test == 5) {
            request.getRequestDispatcher("/MaterialReturnItems_list.jsp").forward(request, response);
        }
    }

    public void doListNew(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        String page_Index = request.getParameter("pageIndex");
        if (page_Index == null || page_Index.equals("")) {
            page_Index = "1";
        }
        int pageNo = Integer.valueOf(page_Index);
//		System.out.println(pageNo);
        int offset = (pageNo - 1) * 18;
//		System.out.println(offset);

        ArrayList<UrgentItems> urgentItems = null;
        urgentItems = getElectronicsItemsList(offset, pageNo * 18);
        request.setAttribute("ElectronicsItemsServlet", urgentItems);
        request.getRequestDispatcher("/ElectronicsItems_list.jsp").forward(request, response);

    }
}
