package com.giec.pack2;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.giec.pack.DbUtil;

/**
 * Servlet implementation class UserServlet
 */
public class UserServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public UserServlet() {
        super();
        // TODO Auto-generated constructor stub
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
		//doGet(request, response);
		String username = request.getParameter("username");
		String password = request.getParameter("password");
		
		System.out.println("登录用户名："+username) ;
		System.out.println("登录密码："+password);
		
		DbUtil db = new DbUtil();
		db.DbUtil();
		Connection con = db.getCon();
		PreparedStatement ps = null ;
		ResultSet rs = null ;
		boolean success = false ;
		String sql = "select * from cux.cux_urgent_user where username= ? and upassword = ?" ;
		try {
			ps = con.prepareStatement(sql);
			ps.setString(1, username) ;
			ps.setString(2, password) ;
			rs = ps.executeQuery();
			//System.out.println("登录查询结果："+rs.next());
			if(rs.next())
			{
				success = true ;
			}
			System.out.println("登录标识："+success);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			try {
				db.closed();
				con.close();
				ps.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		if(success)
		{
			response.sendRedirect(request.getContextPath()+"/urgent/list");
		}else {
			response.sendRedirect(request.getContextPath()+"/error.jsp");
		}
		
	}

}
