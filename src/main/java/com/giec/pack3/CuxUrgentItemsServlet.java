package com.giec.pack3;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;

import javax.servlet.ServletException;
import javax.servlet.SingleThreadModel;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.giec.pack.DbUtil;

/**
 * Servlet implementation class CuxUrgentItemsServlet
 */
public class CuxUrgentItemsServlet extends HttpServlet  /*implements SingleThreadModel*//*implements Runnable*/ {
	private static final long serialVersionUID = 1L;
    //private Integer i = 0 ;    //Servlet 中不要使用实例化成员变量，这会造成数据不一致的问题
    //CountDemo cd = new CountDemo() ; 
	PageInfo pageInfo1 = new PageInfo(1,26) ;
    /**
     * @see HttpServlet#HttpServlet()
     */
    public CuxUrgentItemsServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#service(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String servletPath = request.getServletPath() ;
		System.out.println("请求路径："+servletPath);
		
		if(servletPath == "/CuxUrgentItemsServlet")
		{
			
			selectByPage(request,response);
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
	
	private void selectByPage(HttpServletRequest req,HttpServletResponse resp) throws ServletException,IOException{
		/*
		//定时刷新Servlet页面:5秒钟Servlet页面进行刷新
		resp.setHeader("Refresh", "5");
		System.out.println("CuxUrgentItemsServlet.selectByPage");
		String pageNoStr = req.getParameter("pageNo");
		if(pageNoStr == null || pageNoStr.equals("")) {
			pageNoStr = "1" ;
		}
		String pageSizeStr = req.getParameter("pageSize") ;
		if(pageSizeStr == null || pageSizeStr.equals("")) {
			pageSizeStr = "26" ;
		}
		
		int pageNo = Integer.parseInt(pageNoStr);
		int pageSize = Integer.parseInt(pageSizeStr);
		
		int offset = (pageNo -1) * pageSize ;
		
		//得到当前页的数据集合
		ArrayList<CuxUrgentItems> list = getCurrentPageList(offset,pageSize) ;
		//得到所有数据的数量
		int totalCount = getTotalCount() ;
		//向上取整，算出总的页数
		int totalPage = (int)Math.ceil((double)totalCount / pageSize) ; 
		
		PageInfo pageInfo = new PageInfo(list,pageNo,totalPage,pageSize) ;
		
		req.setAttribute("pageInfo", pageInfo) ;
		req.getRequestDispatcher("/CuxUrgentItems_list.jsp").forward(req, resp);
		*/
		/*
		//定时刷新Servlet页面:5秒钟Servlet页面进行刷新
		resp.setHeader("Refresh", "5");
		System.out.println("CuxUrgentItemsServlet.selectByPage");
		String pageNoStr = req.getParameter("pageNo");
		System.out.println("pageNoStr:"+pageNoStr);
		
		String pageSizeStr = req.getParameter("pageSize") ;
		
		
		int pageNo = 0;//Integer.parseInt(pageNoStr);
		int pageSize = 0 ;
		if(pageSizeStr == null || pageSizeStr.equals("")) {
			pageSizeStr = "26" ;
		}
		pageSize = Integer.parseInt(pageSizeStr);
		//得到所有数据的数量
		int totalCount = getTotalCount() ;
		//向上取整，算出总的页数
		int totalPage = (int)Math.ceil((double)totalCount / pageSize) ; 
		System.out.println("totalPage:"+totalPage);
		if(i>=totalPage) {
			i = 0;
		}
		if(pageNoStr == null || pageNoStr.equals("")) {
			
			pageNoStr = String.valueOf(i) ;
		}
		System.out.println("加载次数："+(i++));
		pageNo = i;//Integer.parseInt(pageNoStr);
		
		
		int offset = (pageNo -1) * pageSize ;
		
		//得到当前页的数据集合
		ArrayList<CuxUrgentItems> list = getCurrentPageList(offset,pageSize*pageNo) ;
		
		
		PageInfo pageInfo = new PageInfo(list,pageNo,totalPage,pageSize) ;
		
		req.setAttribute("last_Page", totalPage) ;
		req.setAttribute("pageInfo", pageInfo) ;
		req.getRequestDispatcher("/CuxUrgentItems_list.jsp").forward(req, resp);
		*/
		//resp.setHeader("Refresh", "5");
		//CountDemo cd = new CountDemo() ;
		//resp.setHeader("Refresh", "5");
		/*System.out.println("CuxUrgentItemsServlet.selectByPage");
		//Integer.valueOf(getTotalCount())
		int pageNo = 0;
		int pageSize = 0 ;
		//String[] pageNoStr = req.getParameterValues("pageNo") ;
		String pageNoStr = req.getParameter("pageNo") ;
		
		System.out.println("pageNoStr:"+pageNoStr);
		
		String pageSizeStr = req.getParameter("pageSize") ;
		System.out.println("pageSizeStr:"+pageSizeStr) ;
		
		if(pageSizeStr == null || pageSizeStr.equals("")) {
			pageSizeStr = "26" ;
		}
		pageSize = Integer.parseInt(pageSizeStr);
		if (pageNoStr == null || pageNoStr.equals("")) {
			pageNoStr = "1" ;
		}
		pageNo = Integer.parseInt(pageNoStr) ;
		
		//得到所有数据的数量
		int totalCount = getTotalCount() ;
		//向上取整，算出总的页数
		int totalPage = (int)Math.ceil((double)totalCount / pageSize) ; 
		System.out.println("totalPage:"+totalPage);
		
		
		
		
		//System.out.println("获得sessionID:"+req.getRequestedSessionId());
		//System.out.println("获得Cookies:"+req.getSession().getId());
		//System.out.println("获得浏览器信息:"+req.getHeader("user-agent"));
		
		int offset = (pageNo -1) * pageSize ;
		
		//得到当前页的数据集合
		ArrayList<CuxUrgentItems> list = getCurrentPageList(offset,pageSize*pageNo) ;
		
		
		PageInfo pageInfo = new PageInfo(list,pageNo,totalPage,pageSize) ;
		System.out.println("pageNo:"+pageNo);
		req.setAttribute("first_Page", 1) ;
		req.setAttribute("last_Page", totalPage) ;
		req.setAttribute("current_Page", pageNo) ;
		req.setAttribute("total_Page", totalPage) ;
		req.setAttribute("pageInfo", pageInfo) ;
		req.getRequestDispatcher("/CuxUrgentItems_list.jsp").forward(req, resp);
//		req.removeAttribute("first_Page");
//		req.removeAttribute("last_Page");
 */
		//定时刷新Servlet页面:5秒钟Servlet页面进行刷新
		//int pageNo = 1;//Integer.parseInt(pageNoStr);
	    //int pageSize = 26 ;
		//PageInfo pageInfo1 = new PageInfo(1,26) ;
		//定时刷新Servlet页面:5秒钟Servlet页面进行刷新
		//resp.setHeader("Refresh", "5");
	    System.out.println("CuxUrgentItemsServlet.selectByPage");
	    //System.out.println("页面设置值:"+req.getAttribute("p1")) ;
	    //String pageNoStr = req.getParameter("pageNo");
	    //System.out.println("pageNoStr:"+pageNoStr);
	    
	    //String pageSizeStr = req.getParameter("pageSize") ;
	    //if(pageSizeStr == null || pageSizeStr.equals("")) {
	    //  pageSizeStr = "26" ;
	    //}
	    //pageSize = Integer.parseInt(pageSizeStr);
	    //得到所有数据的数量
	    int totalCount = getTotalCount() ;
	    //向上取整，算出总的页数
	    int totalPage = (int)Math.ceil((double)totalCount / pageInfo1.getPageSize()) ; 
	    System.out.println("totalPage:"+totalPage);
	    System.out.println("pageNo:"+pageInfo1.getPageNo());
//	    if(i>=totalPage) {
//	      i = 0;
//	    }
//	    if(pageNoStr == null || pageNoStr.equals("")) {
//	      
//	      pageNoStr = String.valueOf(i) ;
//	    }
//	    System.out.println("加载次数："+(i++));
//	    pageNo = i;//Integer.parseInt(pageNoStr);
	    
	    
	    int offset = (pageInfo1.getPageNo() -1) * pageInfo1.getPageSize() ;
	    
	    //得到当前页的数据集合
	    ArrayList<CuxUrgentItems> list = getCurrentPageList(offset,pageInfo1.getPageSize()*pageInfo1.getPageNo()) ;
	    
	    
	    PageInfo pageInfo = new PageInfo(list,pageInfo1.getPageNo(),totalPage,pageInfo1.getPageSize()) ;
	    
	    req.setAttribute("last_Page", totalPage) ;
	    req.setAttribute("pageInfo", pageInfo) ;
	    req.setAttribute("pageInfo1", pageInfo1) ;
	    //req.setAttribute("page_No", pageInfo.getPageNo()) ;
	    req.getRequestDispatcher("/CuxUrgentItems_list.jsp").forward(req, resp);
//	    if(pageInfo1.getPageNo() >= totalPage)
//	    {
//	    	pageInfo1.setPageNo(1);
//	    }else {
//	    	pageInfo1.setPageNo(pageInfo1.getPageNo()+1) ;
//	    }
//	    
//	    System.out.println(pageInfo1.getPageNo());
	}
	private int getTotalCount() {
		// TODO Auto-generated method stub
		DbUtil db = new DbUtil() ;
		Connection conn = null ;
		PreparedStatement statement = null ;
	    ResultSet resultSet = null ;
	    int totalCount = 0 ;
	    
	    
	    try {
	    	conn = db.getCon() ;
		    String sql = "select count(*) from Cux_Urgent_Items_V" ;
			statement = conn.prepareStatement(sql) ;
			resultSet = statement.executeQuery() ;
			//这里用 while 和 if 都可以
			if(resultSet.next()) {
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
	    
		
		
		return totalCount;
	}

	//获取当前页的信息
	private ArrayList<CuxUrgentItems> getCurrentPageList(int offset, int pageSize) {
		// TODO Auto-generated method stub
		//连接数据库
		DbUtil db = new DbUtil() ;
		Connection conn = null ;
		PreparedStatement statement = null ;
		ResultSet resultSet = null ;
		ArrayList<CuxUrgentItems> list = new ArrayList<CuxUrgentItems>() ;
		
		
		try {
			conn = db.getCon() ;
			String sql = "select *\r\n"
					+ "  from (select rownum rn, t1.* from Cux_Urgent_Items_V t1)\r\n"
					+ " where 1 = 1\r\n"
					+ "   and rn > ?\r\n"
					+ "   and rn <= ?" ;
			statement = conn.prepareStatement(sql) ;
			statement.setInt(1, offset);
			statement.setInt(2, pageSize);
			System.out.println("offset:"+offset);
			System.out.println("pageSize:"+pageSize);
			System.out.println(statement);
			resultSet = statement.executeQuery();
			while(resultSet.next()) {
				String warehouse_keeper = resultSet.getString("warehouse_keeper") ;
				String priority_level = resultSet.getString("priority_level") ;
				String item_code = resultSet.getString("item_code") ;
				String item_desc = resultSet.getString("item_desc") ;
				String delivery_num = resultSet.getString("delivery_num") ;
				String vendor_name = resultSet.getString("vendor_name") ;
				Integer received_qty = resultSet.getInt("received_qty") ;
				Date received_date = resultSet.getDate("received_date") ;
				Integer accepted_qty = resultSet.getInt("accepted_qty") ;
				Integer rejected_qty = resultSet.getInt("rejected_qty") ;
				Date checked_date = resultSet.getDate("checked_date") ;
				String item_status = resultSet.getString("item_status") ;
				CuxUrgentItems cuxUrgentItems = new CuxUrgentItems(warehouse_keeper,priority_level,item_code,item_desc,delivery_num,vendor_name,received_qty,received_date,accepted_qty,rejected_qty,checked_date,item_status);
				list.add(cuxUrgentItems) ;
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			
			try {
				db.closed();
				conn.close();statement.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
		}
		
		return list;
	}

	
	

}
