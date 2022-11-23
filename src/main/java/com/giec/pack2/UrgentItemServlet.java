package com.giec.pack2;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.SingleThreadModel;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.giec.pack.DbUtil;

/**
 * Servlet implementation class UrgentItemServlet
 */
public class UrgentItemServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public UrgentItemServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#service(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		String servletPath = request.getServletPath();
		System.out.println("请求路径："+servletPath);
		System.out.println("急料列表......1") ;
		if(servletPath == "/urgent/list") {
			System.out.println("急料列表......2") ;
			doList(request,response);
			//break ;
		}else if(servletPath == "/urgent/detail") {
			doDetail(request,response);
		}else if(servletPath == "/urgent/delete") {
			doDel(request,response);
		}else if(servletPath == "/urgent/add") {
			doAdd(request,response);
		}else if(servletPath == "/urgent/modify") {
			doModify(request,response) ;
		}
		
		
		
	}

	private void doDetail(HttpServletRequest request, HttpServletResponse response) throws ServletException,IOException{
		// TODO Auto-generated method stub
		UrgentItem urgentItem = new UrgentItem() ;
		//获取急料ID
		String urgentId = request.getParameter("urgentid") ;
		System.out.println("待修改的急料ID："+urgentId);
		
		//连接数据库
		DbUtil db = new DbUtil() ;
		Connection conn = null ;
		PreparedStatement ps = null ;
		ResultSet rs = null ;
		
		
		try {
			conn = db.getCon() ;
			String sql = "select urgent_id,line_num,wip_name,wip_complete_date,item_num,item_desc,per_unit_qty,required_qty,released_qty,due_out_qty,due_del_qty,due_qc_qty,pr_reply,product_line_time from cux.cux_urgent_item_board  where urgent_id = ?";
			ps = conn.prepareStatement(sql) ;
			ps.setInt(1, Integer.valueOf(urgentId));
			rs = ps.executeQuery() ;
			//System.out.println("修改查到的数据："+rs.next());
			if(rs.next()) {
				Integer urgent_Id = rs.getInt("urgent_id");
				String lineNum = rs.getString("line_num");
				String wipName = rs.getString("wip_name");
				String wipCompleteDate = rs.getString("wip_complete_date");
				String itemNum = rs.getString("item_num");
				String itemDesc = rs.getString("item_desc");
				String perUnitQty = rs.getString("per_unit_qty") ;
				String requiredQty = rs.getString("required_qty");
				String releasedQty = rs.getString("released_qty") ;
				String dueOutQty = rs.getString("due_out_qty") ;
				String dueDelQty = rs.getString("due_del_qty") ;
				String dueQcQty = rs.getString("due_qc_qty") ;
				String prReply = rs.getString("pr_reply");
				String productLineTime = rs.getString("product_line_time") ;
				
				System.out.println("编号："+urgentId+",行号："+lineNum+",工单号："+wipName+",完成日期："+wipCompleteDate+",物料编码："+itemNum);
				//封装成 java 对象
				urgentItem.setUrgentId(urgent_Id);
				urgentItem.setLineNum(lineNum);
				urgentItem.setWipName(wipName);
				urgentItem.setWipCompleteDate(wipCompleteDate);
				urgentItem.setItemNum(itemNum);
				urgentItem.setItemDesc(itemDesc);
				urgentItem.setPerUnitQty(perUnitQty);
				urgentItem.setRequiredQty(requiredQty);
				urgentItem.setReleasedQty(releasedQty);
				urgentItem.setDueOutQty(dueOutQty);
				urgentItem.setDueDelQty(dueDelQty);
				urgentItem.setDueQcQty(dueQcQty);
				urgentItem.setPrReply(prReply);
				urgentItem.setProductLineTime(productLineTime);
			}
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			try {
				db.closed();
				conn.close();
				ps.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		//将 java 对象放到请求域中
		request.setAttribute("urgentItem", urgentItem);
		/*
		//转发（不要重定向，此时 jsp 只是展示数据）
		request.getRequestDispatcher("/detail.jsp").forward(request, response);
		
		String f = request.getParameter("f");
		if("m".equals(f)) {
			//转发的修改页面
			request.getRequestDispatcher("/edit.jsp").forward(request, response);
		}else if("d".equals(f)) {
			//转发到详情页面
			request.getRequestDispatcher("/detail.jsp").forward(request, response);		
		}
		*/
		String forward = "/"+request.getParameter("f")+".jsp";
		System.out.println("访问地址："+forward);
		request.getRequestDispatcher(forward).forward(request, response);		
		
	}

	private void doModify(HttpServletRequest request, HttpServletResponse response) throws ServletException,IOException {
		// TODO Auto-generated method stub
		//解决请求体中的中文乱码问题
		//request.getRequestDispatcher("UTF-8");
		//response.setCharacterEncoding("UTF-8");
		//response.setContentType("text/html;charset=UTF-8");
		//System.out.println("查看请求的字符集："+request.getCharacterEncoding());
		//response.setLocale(new java.util.Locale("zh","CN"));
		request.setCharacterEncoding("UTF-8");
		//获取表单中的数据
		String urgentId = request.getParameter("urgentid");
		String lineNum = request.getParameter("linenum");
		String wipName = request.getParameter("wipname") ;
		String wipCompleteDate = request.getParameter("wipcompletedate") ;
		String itemNum = request.getParameter("itemnum");
		String itemDesc = request.getParameter("itemdesc");
		String perUnitQty = request.getParameter("perunitqty");
		String requiredQty = request.getParameter("requiredqty");
		String releasedQty = request.getParameter("releasedqty");
		String dueOutQty = request.getParameter("dueoutqty") ;
		String dueDelQty = request.getParameter("duedelqty");
		String dueQcQty = request.getParameter("dueqcqty") ;
		String prReply = request.getParameter("prreply") ;
		String productLineTime = request.getParameter("productlinetime") ;
		
		System.out.println("物料描述："+itemDesc);
		
		//连接数据库执行更新操作
		DbUtil db = new DbUtil() ;
		Connection conn = null ;
		PreparedStatement ps = null ;
		int count = 0 ;
		
		try {
			conn = db.getCon() ;
			String sql = "update cux.cux_urgent_item_board set line_num = ?,wip_name = ?,wip_complete_date = ?,item_num = ?,item_desc = ?,per_unit_qty = ?,required_qty = ?,released_qty = ?,due_out_qty = ?,due_del_qty = ?,due_qc_qty = ?,pr_reply = ?,product_line_time = ? where urgent_id = ?" ;
			ps = conn.prepareStatement(sql) ;
			ps.setString(1, lineNum);
			ps.setString(2, wipName);
			ps.setString(3, wipCompleteDate);
			ps.setString(4, itemNum);
			ps.setString(5, itemDesc);
			ps.setString(6, perUnitQty);
			ps.setString(7, requiredQty);
			ps.setString(8, releasedQty);
			ps.setString(9, dueOutQty);
			ps.setString(10, dueDelQty);
			ps.setString(11, dueQcQty);
			ps.setString(12, prReply);
			ps.setString(13, productLineTime);
			
			ps.setInt(14, Integer.valueOf(urgentId));
			count = ps.executeUpdate() ;
			System.out.println("修改结果："+count);
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			
			try {
				db.closed();
				conn.close();
				ps.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
		}
		
		if(count == 1) {
			//修改成功，重定向到 急料列表
			response.sendRedirect(request.getContextPath()+"/urgent/list");
		}
		
		
		
	}

	private void doAdd(HttpServletRequest request, HttpServletResponse response) throws ServletException,IOException {
		// TODO Auto-generated method stub
		//解决请求中的中文乱码问题
		request.getRequestDispatcher("UTF-8");
		//获取急料信息
		String lineNum = request.getParameter("linenum");
		String wipName = request.getParameter("wipname");
		String wipCompleteDate = request.getParameter("wipcompletedate");
		String itemNum = request.getParameter("itemnum");
		
		//连接数据库执行 insert 语句
		DbUtil db = new DbUtil() ;
		Connection conn = null ;
		PreparedStatement ps = null ;
		int count = 0 ;
		
		try {
			conn = db.getCon();
			String sql = "insert into cux.cux_urgent_item_board(urgent_id,line_num,wip_name,wip_complete_date,item_num) values(cux.cux_urgent_item_board_s.nextval,?,?,?,?)" ;
			ps = conn.prepareStatement(sql) ;
			//ps.setString(1, "cux.cux_urgent_item_board_s.nextval");
			//ps.setInt(1, "cux.cux_urgent_item_board_s.nextval");
			ps.setString(1, lineNum);
			ps.setString(2, wipName);
			ps.setString(3, wipCompleteDate);
			ps.setString(4, itemNum);
			count = ps.executeUpdate() ;
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			db.closed();
			try {
				conn.close();
				ps.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		if(count == 1) {
			//添加成功，重定向到返回到 list 页面
			response.sendRedirect(request.getContextPath()+"/urgent/list");
		}
		
	}

	private void doDel(HttpServletRequest request, HttpServletResponse response) throws ServletException,IOException {
		// TODO Auto-generated method stub
		//根据急料ID，删除急料
		//获取急料ID
		String urgentId = request.getParameter("urgentid");
		System.out.println("待删除的急料编号："+urgentId);
		//连接数据库
		DbUtil db = new DbUtil() ;
		Connection conn = null ;
		PreparedStatement ps = null ;
		int count = 0 ;
		
		try {
			conn = db.getCon();
			String sql = "delete from cux.cux_urgent_item_board where urgent_id = ?" ;
			ps = conn.prepareStatement(sql);
			ps.setInt(1, Integer.valueOf(urgentId));
			count = ps.executeUpdate();
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			db.closed();
			try {
				conn.close();
				ps.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
		}
		if(count == 1) {
			//删除成功，重定向回到 list 页面
			response.sendRedirect(request.getContextPath()+"/urgent/list");
		}
	}

	private void doList(HttpServletRequest request, HttpServletResponse response) throws ServletException,IOException {
		// TODO Auto-generated method stub
		//准备一个容器来存储急料
		List<UrgentItem> urgentItems = new ArrayList<UrgentItem>();
		//连接数据库
		DbUtil db = new DbUtil();
		Connection conn = null ;
		PreparedStatement ps = null ;
		ResultSet rs = null ;
		
		try {
			//建立连接
			conn = db.getCon();
			//获取预编译的操作对象
			String sql = "select urgent_id,line_num,wip_name,wip_complete_date,item_num,item_desc,per_unit_qty,required_qty,released_qty,due_out_qty,due_del_qty,due_qc_qty,pr_reply,product_line_time,attribute2 from cux.cux_urgent_item_board " ;
			ps = conn.prepareStatement(sql) ;
			//执行SQL 查询
			rs = ps.executeQuery();
			//处理结果值
			while(rs.next()) {
				String urgentId = rs.getString("urgent_id") ;
				String lineNum = rs.getString("line_num");
				String wipName = rs.getString("wip_name");
				String wipCompleteDate = rs.getString("wip_complete_date");
				String itemNum = rs.getString("item_num") ;
				String itemDesc = rs.getString("item_desc") ;
				String perUnitQty = rs.getString("per_unit_qty") ;
				String requiredQty = rs.getString("required_qty");
				String releasedQty = rs.getString("released_qty") ;
				String dueOutQty = rs.getString("due_out_qty") ;
				String dueDelQty = rs.getString("due_del_qty");
				String dueQcQty = rs.getString("due_qc_qty") ;
				String prReply = rs.getString("pr_reply") ;
				String productLineTime = rs.getString("product_line_time") ;
				String attribute2 = rs.getString("attribute2") ;
				//将以上零散的数据封装成 java 对象
				UrgentItem urgentItem = new UrgentItem();
				urgentItem.setUrgentId(Integer.valueOf(urgentId));
				urgentItem.setLineNum(lineNum);
				urgentItem.setWipName(wipName);
				urgentItem.setWipCompleteDate(wipCompleteDate);
				urgentItem.setItemNum(itemNum);
				urgentItem.setItemDesc(itemDesc);
				urgentItem.setPerUnitQty(perUnitQty);
				urgentItem.setRequiredQty(requiredQty);
				urgentItem.setReleasedQty(releasedQty);
				urgentItem.setDueOutQty(dueOutQty);
				urgentItem.setDueDelQty(dueDelQty);
				urgentItem.setDueQcQty(dueQcQty);
				urgentItem.setPrReply(prReply);
				urgentItem.setProductLineTime(productLineTime);
				urgentItem.setAttribute2(attribute2); 
				
				//将急料对象添加到 list 集合中
				urgentItems.add(urgentItem);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			db.closed();
			try {
				conn.close();
				ps.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
		}
		
		//将一个集合请求放到请求域中
		request.setAttribute("urgentList", urgentItems);
		//转发（不要重定向，此时 jsp 只是展示数据）
		request.getRequestDispatcher("/list.jsp").forward(request, response) ;		
		
	}
	
	private int getTotalRecords(HttpServletRequest request,HttpServletResponse response) throws ServletException,IOException
	{
		DbUtil db = new DbUtil() ;
		Connection conn = null ;
		PreparedStatement statement = null ;
		ResultSet resultset = null ;
		int totalcount = 0 ;
		
		
		return 0 ;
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

}
