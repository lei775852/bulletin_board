package com.giec.pack4;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import javax.servlet.ServletException;
import javax.servlet.SingleThreadModel;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.giec.pack.DbUtil;

/**
 * Servlet implementation class UrgentItemsServlet
 */
public  class UrgentItemsServlet extends HttpServlet /*implements SingleThreadModel*/{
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
		String servletPath = request.getServletPath() ;
		System.out.println("请求路径为："+servletPath) ;
		if(servletPath == "/UrgentItemsServlet")
		{
			doList(request,response,1) ;

		}
		if(servletPath == "/UrgentItemsServletNew")
		{
			doList(request,response,2) ;

		}
		if(servletPath == "/ElectronicsItemsServlet")
		{
			//doList(request,response,3) ;
			doListNew(request,response);
		}
		if(servletPath == "/ElectronicsItemsServletNew")
		{
			doList(request,response,4) ;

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
	/*private*/public int getTotalCount()
	{
		DbUtil db = new DbUtil();
		Connection conn = null ;
		PreparedStatement statement = null ;
		ResultSet resultSet = null ;
		int totalCount = 0 ;
		
		
		try {
			conn = db.getCon() ;
			String sql = "select count(*) from Cux_Urgent_Items_V where warehouse_keeper in ('WH31','WH32','WH33','WH34','WH35','WH36','WH37','WH38','WH39','WH40','WH41','WH42')" ;
			statement = conn.prepareStatement(sql) ;
			resultSet = statement.executeQuery() ;
			//这里使用 while 和 if 都可以
			if(resultSet.next())
			{
				//代表第一列
				totalCount = resultSet.getInt(1) ;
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
		
		return totalCount ;
	}

	/*private*/public int getTotalCountNew()
	{
		DbUtil db = new DbUtil();
		Connection conn = null ;
		PreparedStatement statement = null ;
		ResultSet resultSet = null ;
		int totalCount = 0 ;


		try {
			conn = db.getCon() ;
			String sql = "select count(*) from Cux_Urgent_Items_V where warehouse_keeper in ('WH21','WH22','WH23','WH24','WH25','WH26','WH27','WH28','WH29')" ;
			statement = conn.prepareStatement(sql) ;
			resultSet = statement.executeQuery() ;
			//这里使用 while 和 if 都可以
			if(resultSet.next())
			{
				//代表第一列
				totalCount = resultSet.getInt(1) ;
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

		return totalCount ;
	}
	
	//获取当前页的信息
	/*private*/public ArrayList<UrgentItems> getCurrentPageList(int offset,int pagesize){
		//连接数据库
		DbUtil db = new DbUtil() ;
		Connection conn = null ;
		PreparedStatement statement = null ; 
		ResultSet resultset = null ;
		ArrayList<UrgentItems> list = new ArrayList<UrgentItems>() ;
		
		
		
		try {
			conn = db.getCon() ;
//			String sql = "select *\r\n"
//					+ "  from (select rownum rn, t1.* from Cux_Urgent_Items_V t1)\r\n"
//					+ " where 1 = 1\r\n"
//					+ "   and rn > ?\r\n"
//					+ "   and rn <= ?"
//                    + "   and warehouse_keeper in ('WH31','WH32','WH33','WH34','WH35','WH36','WH37','WH38','WH39','WH40','WH41','WH42')";
			String sql ="select *  from \n" +
					"(select rownum as rn,t1.* from Cux_Urgent_Items_V t1 where rownum >0 and warehouse_keeper in ('WH31','WH32','WH33','WH34','WH35','WH36','WH37','WH38','WH39','WH40','WH41','WH42'))\n" +
					"where rn between ? and ?";
			statement = conn.prepareStatement(sql) ;
			statement.setInt(1, offset);
			statement.setInt(2, pagesize);
			
			resultset = statement.executeQuery() ;
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm") ;
			
			while(resultset.next())
			{
				Integer seq_num = resultset.getInt("seq_num");
				String warehouse_keeper = resultset.getString("warehouse_keeper") ;
				String priority_level = resultset.getString("priority_level") ;
				String item_code = resultset.getString("item_code") ;
				String item_desc = resultset.getString("item_desc") ;
				String delivery_num = resultset.getString("delivery_num") ;
				if(delivery_num==null||delivery_num.equals(""))
				{
					delivery_num = "" ;
				}
				String vendor_name = resultset.getString("vendor_name") ;
				Integer received_qty = resultset.getInt("received_qty") ;
				//Date received_date = resultset.getDate("received_date") ;
				Date received_date = resultset.getDate("received_date") ;
				//System.out.println("resultset.getDate(\"received_date\"):"+resultset.getDate("received_date"));
				//System.out.println("resultset.getTime(\"received_date\"):"+resultset.getTime("received_date"));
				//System.out.println("received_date:"+received_date);
				String str_received_date = resultset.getDate("received_date")+" "+resultset.getTime("received_date") ;
				//System.out.println("str_received_date:"+str_received_date);
				//System.out.println("sub_received_date:"+sdf.format(sdf.parse(str_received_date)));
				Integer accepted_qty = resultset.getInt("accepted_qty") ;
				Integer rejected_qty = resultset.getInt("rejected_qty") ;
				Date checked_date = resultset.getDate("checked_date") ;
				
				String str_checked_date = resultset.getDate("checked_date")+" "+resultset.getTime("checked_date") ;
				//System.out.println("str_checked_date:"+str_checked_date);
				if(checked_date == null || checked_date.equals(""))
				{
					str_checked_date = "" ;
				}
				else
				{
					str_checked_date = sdf.format(sdf.parse(str_checked_date)) ;
				}
				//System.out.println("str_checked_date:"+str_checked_date);
				String item_status = resultset.getString("item_status") ;
				if(item_status==null ||item_status.equals(""))
				{
					item_status = "否";
				}
//				UrgentItems ui = new UrgentItems(warehouse_keeper,priority_level,item_code,item_desc,delivery_num,
//												 vendor_name,received_qty,received_date,accepted_qty,rejected_qty,
//												 checked_date,item_status);
				UrgentItems ui = new UrgentItems(seq_num,warehouse_keeper,priority_level,item_code,item_desc,delivery_num,
						 vendor_name,received_qty,/*sdf.format(received_date)*/sdf.format(sdf.parse(str_received_date)),accepted_qty,rejected_qty,
						 str_checked_date,item_status);
				list.add(ui) ;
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
		
		return list ;
	}

	public ArrayList<UrgentItems> getCurrentPageListAll(){
		//连接数据库
		DbUtil db = new DbUtil() ;
		Connection conn = null ;
		PreparedStatement statement = null ;
		ResultSet resultset = null ;
		ArrayList<UrgentItems> list = new ArrayList<UrgentItems>() ;
		try {
			conn = db.getCon() ;
			String sql = "select * from (select rownum rn, t1.* from Cux_Urgent_Items_V t1 where warehouse_keeper in ('WH31','WH32','WH33','WH34','WH35','WH36','WH37','WH38','WH39','WH40','WH41','WH42'))";
			statement = conn.prepareStatement(sql) ;
			resultset = statement.executeQuery() ;
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm") ;

			while(resultset.next())
			{
				Integer seq_num = resultset.getInt("seq_num");
				String warehouse_keeper = resultset.getString("warehouse_keeper") ;
				String priority_level = resultset.getString("priority_level") ;
				String item_code = resultset.getString("item_code") ;
				String item_desc = resultset.getString("item_desc") ;
				String delivery_num = resultset.getString("delivery_num") ;
				if(delivery_num==null||delivery_num.equals(""))
				{
					delivery_num = "" ;
				}
				String vendor_name = resultset.getString("vendor_name") ;
				Integer received_qty = resultset.getInt("received_qty") ;
				//Date received_date = resultset.getDate("received_date") ;
				Date received_date = resultset.getDate("received_date") ;
				//System.out.println("resultset.getDate(\"received_date\"):"+resultset.getDate("received_date"));
				//System.out.println("resultset.getTime(\"received_date\"):"+resultset.getTime("received_date"));
				//System.out.println("received_date:"+received_date);
				String str_received_date = resultset.getDate("received_date")+" "+resultset.getTime("received_date") ;
				//System.out.println("str_received_date:"+str_received_date);
				//System.out.println("sub_received_date:"+sdf.format(sdf.parse(str_received_date)));
				Integer accepted_qty = resultset.getInt("accepted_qty") ;
				Integer rejected_qty = resultset.getInt("rejected_qty") ;
				Date checked_date = resultset.getDate("checked_date") ;

				String str_checked_date = resultset.getDate("checked_date")+" "+resultset.getTime("checked_date") ;
				//System.out.println("str_checked_date:"+str_checked_date);
				if(checked_date == null || checked_date.equals(""))
				{
					str_checked_date = "" ;
				}
				else
				{
					str_checked_date = sdf.format(sdf.parse(str_checked_date)) ;
				}
				//System.out.println("str_checked_date:"+str_checked_date);
				String item_status = resultset.getString("item_status") ;
				if(item_status==null ||item_status.equals(""))
				{
					item_status = "否";
				}
//				UrgentItems ui = new UrgentItems(warehouse_keeper,priority_level,item_code,item_desc,delivery_num,
//												 vendor_name,received_qty,received_date,accepted_qty,rejected_qty,
//												 checked_date,item_status);
				UrgentItems ui = new UrgentItems(seq_num,warehouse_keeper,priority_level,item_code,item_desc,delivery_num,
						vendor_name,received_qty,/*sdf.format(received_date)*/sdf.format(sdf.parse(str_received_date)),accepted_qty,rejected_qty,
						str_checked_date,item_status);
				list.add(ui) ;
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

		return list ;
	}

	/*private*/public ArrayList<UrgentItems> getElectronicsItemsList(int offset,int pagesize){
		//连接数据库
		DbUtil db = new DbUtil() ;
		Connection conn = null ;
		PreparedStatement statement = null ;
		ResultSet resultset = null ;
		ArrayList<UrgentItems> list = new ArrayList<UrgentItems>() ;



		try {
			conn = db.getCon() ;
//			String sql = "select *\r\n"
//					+ "  from (select rownum rn, t1.* from Cux_Urgent_Items_V t1)\r\n"
//					+ " where 1 = 1\r\n"
//					+ "   and rn > ?\r\n"
//					+ "   and rn <= ?"
//                    + "   and warehouse_keeper in ('WH21','WH22','WH23','WH24','WH25','WH26','WH27','WH28','WH29')";
			String sql ="select *  from \n" +
					"(select rownum as rn,t1.* from Cux_Urgent_Items_V t1 where rownum >0 and warehouse_keeper in ('WH21','WH22','WH23','WH24','WH25','WH26','WH27','WH28','WH29'))\n" +
					"where rn between ? and ?";
			statement = conn.prepareStatement(sql) ;
			statement.setInt(1, offset);
			statement.setInt(2, pagesize);

			resultset = statement.executeQuery() ;
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm") ;

			while(resultset.next())
			{
				Integer seq_num = resultset.getInt("seq_num");
				String warehouse_keeper = resultset.getString("warehouse_keeper") ;
				String priority_level = resultset.getString("priority_level") ;
				String item_code = resultset.getString("item_code") ;
				String item_desc = resultset.getString("item_desc") ;
				String delivery_num = resultset.getString("delivery_num") ;
				if(delivery_num==null||delivery_num.equals(""))
				{
					delivery_num = "" ;
				}
				String vendor_name = resultset.getString("vendor_name") ;
				Integer received_qty = resultset.getInt("received_qty") ;
				//Date received_date = resultset.getDate("received_date") ;
				Date received_date = resultset.getDate("received_date") ;
				//System.out.println("resultset.getDate(\"received_date\"):"+resultset.getDate("received_date"));
				//System.out.println("resultset.getTime(\"received_date\"):"+resultset.getTime("received_date"));
				//System.out.println("received_date:"+received_date);
				String str_received_date = resultset.getDate("received_date")+" "+resultset.getTime("received_date") ;
				//System.out.println("str_received_date:"+str_received_date);
				//System.out.println("sub_received_date:"+sdf.format(sdf.parse(str_received_date)));
				Integer accepted_qty = resultset.getInt("accepted_qty") ;
				Integer rejected_qty = resultset.getInt("rejected_qty") ;
				Date checked_date = resultset.getDate("checked_date") ;

				String str_checked_date = resultset.getDate("checked_date")+" "+resultset.getTime("checked_date") ;
				//System.out.println("str_checked_date:"+str_checked_date);
				if(checked_date == null || checked_date.equals(""))
				{
					str_checked_date = "" ;
				}
				else
				{
					str_checked_date = sdf.format(sdf.parse(str_checked_date)) ;
				}
				//System.out.println("str_checked_date:"+str_checked_date);
				String item_status = resultset.getString("item_status") ;
				if(item_status==null ||item_status.equals(""))
				{
					item_status = "否";
				}
//				UrgentItems ui = new UrgentItems(warehouse_keeper,priority_level,item_code,item_desc,delivery_num,
//												 vendor_name,received_qty,received_date,accepted_qty,rejected_qty,
//												 checked_date,item_status);
				UrgentItems ui = new UrgentItems(seq_num,warehouse_keeper,priority_level,item_code,item_desc,delivery_num,
						vendor_name,received_qty,/*sdf.format(received_date)*/sdf.format(sdf.parse(str_received_date)),accepted_qty,rejected_qty,
						str_checked_date,item_status);
				list.add(ui) ;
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

		return list ;
	}

	public ArrayList<UrgentItems> getElectronicsItemsListAll(){
		//连接数据库
		DbUtil db = new DbUtil() ;
		Connection conn = null ;
		PreparedStatement statement = null ;
		ResultSet resultset = null ;
		ArrayList<UrgentItems> list = new ArrayList<UrgentItems>() ;
		try {
			conn = db.getCon() ;
			String sql = "select * from (select rownum rn, t1.* from Cux_Urgent_Items_V t1 where warehouse_keeper in ('WH21','WH22','WH23','WH24','WH25','WH26','WH27','WH28','WH29'))";
			statement = conn.prepareStatement(sql) ;
			resultset = statement.executeQuery() ;
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm") ;

			while(resultset.next())
			{
//				if (resultset.getString("warehouse_keeper").equals("WH31")){
					Integer seq_num = resultset.getInt("seq_num");
					String warehouse_keeper = resultset.getString("warehouse_keeper") ;
					String priority_level = resultset.getString("priority_level") ;
					String item_code = resultset.getString("item_code") ;
					String item_desc = resultset.getString("item_desc") ;
					String delivery_num = resultset.getString("delivery_num") ;
					if(delivery_num==null||delivery_num.equals(""))
					{
						delivery_num = "" ;
					}
					String vendor_name = resultset.getString("vendor_name") ;
					Integer received_qty = resultset.getInt("received_qty") ;
					//Date received_date = resultset.getDate("received_date") ;
					Date received_date = resultset.getDate("received_date") ;
					//System.out.println("resultset.getDate(\"received_date\"):"+resultset.getDate("received_date"));
					//System.out.println("resultset.getTime(\"received_date\"):"+resultset.getTime("received_date"));
					//System.out.println("received_date:"+received_date);
					String str_received_date = resultset.getDate("received_date")+" "+resultset.getTime("received_date") ;
					//System.out.println("str_received_date:"+str_received_date);
					//System.out.println("sub_received_date:"+sdf.format(sdf.parse(str_received_date)));
					Integer accepted_qty = resultset.getInt("accepted_qty") ;
					Integer rejected_qty = resultset.getInt("rejected_qty") ;
					Date checked_date = resultset.getDate("checked_date") ;

					String str_checked_date = resultset.getDate("checked_date")+" "+resultset.getTime("checked_date") ;
					//System.out.println("str_checked_date:"+str_checked_date);
					if(checked_date == null || checked_date.equals(""))
					{
						str_checked_date = "" ;
					}
					else
					{
						str_checked_date = sdf.format(sdf.parse(str_checked_date)) ;
					}
					//System.out.println("str_checked_date:"+str_checked_date);
					String item_status = resultset.getString("item_status") ;
					if(item_status==null ||item_status.equals(""))
					{
						item_status = "否";
					}
//				UrgentItems ui = new UrgentItems(warehouse_keeper,priority_level,item_code,item_desc,delivery_num,
//												 vendor_name,received_qty,received_date,accepted_qty,rejected_qty,
//												 checked_date,item_status);
					UrgentItems ui = new UrgentItems(seq_num,warehouse_keeper,priority_level,item_code,item_desc,delivery_num,
							vendor_name,received_qty,/*sdf.format(received_date)*/sdf.format(sdf.parse(str_received_date)),accepted_qty,rejected_qty,
							str_checked_date,item_status);
					list.add(ui) ;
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

		return list ;
	}
	
	//获得当前记录
	public void doList(HttpServletRequest request,HttpServletResponse response ,int test) throws ServletException, IOException{
		
		String page_Index = request.getParameter("pageIndex") ;
		if(page_Index == null || page_Index.equals(""))
		{
			page_Index = "1" ;
		}
		int pageNo = Integer.valueOf(page_Index) ;
		int offset = (pageNo - 1) * 19 ;
//		ArrayList<UrgentItems> urgentItems = getCurrentPageList(offset,pageNo*26) ;
		ArrayList<UrgentItems> urgentItems = null;
		if (test==1) {
			urgentItems = getCurrentPageList(offset, pageNo * 19);
//			request.setAttribute("urgentItems", urgentItems);
		}else if (test==2){
			urgentItems = getCurrentPageListAll();
//			request.setAttribute("urgentItems", urgentItems);
		}else if (test==3){
//			urgentItems = getElectronicsItemsList(offset, pageNo * 20);
//			request.setAttribute("ElectronicsItemsServlet", urgentItems);
		}else if (test==4){
			urgentItems = getElectronicsItemsListAll();
		}
		request.setAttribute("urgentItems", urgentItems);


		if (test ==1) {
			request.getRequestDispatcher("/UrgentItems_list.jsp").forward(request, response) ;
		}else if (test==2){
			request.getRequestDispatcher("/UrgentItems_list_new.jsp").forward(request, response) ;
		}else if (test==3){
			request.getRequestDispatcher("/ElectronicsItems_list.jsp").forward(request, response) ;
		}else if (test==4){
			request.getRequestDispatcher("/ElectronicsItems_list_new.jsp").forward(request, response) ;
		}
	}

	public void doListNew(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException{

		String page_Index = request.getParameter("pageIndex") ;
		if(page_Index == null || page_Index.equals(""))
		{
			page_Index = "1" ;
		}
		int pageNo = Integer.valueOf(page_Index) ;
//		System.out.println(pageNo);
		int offset = (pageNo - 1) * 20 ;
//		System.out.println(offset);

		ArrayList<UrgentItems> urgentItems = null;
		urgentItems = getElectronicsItemsList(offset, pageNo * 20);
		request.setAttribute("ElectronicsItemsServlet", urgentItems);
		request.getRequestDispatcher("/ElectronicsItems_list.jsp").forward(request, response) ;

	}
}
