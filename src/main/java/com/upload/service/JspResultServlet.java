package com.upload.service;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.giec.pack.DbUtil;
import com.giec.pack.News;

import jxl.Cell;
import jxl.Sheet;
import jxl.Workbook;
import jxl.read.biff.BiffException;

/**
 * Servlet implementation class JspResultServlet
 * 这是一个模拟JSP产生输出的 Servlet  程序，它里面几乎没有任何业务处理逻辑，只负责产生显示给用户的网页文档内容
 */
public class JspResultServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public JspResultServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#service(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.setContentType("text/html;charset=UTF-8");
		//禁止浏览器缓存
		response.setDateHeader("Expires", 0);
		response.setHeader("Cache-Control", "no-cache");
		response.setHeader("Pragma", "no-cache");
		
		PrintWriter out = response.getWriter();
		News news = (News) request.getAttribute("news");
		System.out.println(request.getAttribute("news"));
		String result = null ;
		//将fileName的文件内容解析出来
		try {
			//将fileName的文件解析数据存入数据库中
			result = excel2Db(news.getFilename());
			System.out.println("表格解析导入数据库状态："+result);
			if(result == "Success") {
				System.out.println("表格解析导入数据库成功...");
				if(news != null)	//表格数据解析成功，同时表格数据导入数据库成功，才弹出提示告诉用户导入成功
				{
					out.println("<h1>文件上传结果如下：<h1>");
					out.println("工号："+news.getSno()+"<br/>");
					out.println("姓名："+news.getSname()+"<br/>");
					out.println("文件："+news.getFilename()+"<br/>");
					out.println("结果：文件导入成功！"+"<br/>");
				}
				
				
			}else if(result == "Error") { 
				System.out.println("表格解析导入数据库失败...");
				out.println("<h1>文件上传结果如下：<h1>");
				out.println("工号："+news.getSno()+"<br/>");
				out.println("姓名："+news.getSname()+"<br/>");
				out.println("文件："+news.getFilename()+"<br/>");
				out.println("结果：文件导入失败！"+"<br/>");
			}
			
			
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (BiffException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
		
		out.close();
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
	
	/*
	 * 根据 xlsFilePath 对应的 xls 文件，将其内容读取出来，并写入数据库中
	 * */
	protected String excel2Db(String xlsFilePath) throws FileNotFoundException,IOException, BiffException
	{
		//******************************************************************
		// 将传递过来路径的xls文件的第一个sheet的内容拼接为字符串
		//******************************************************************
		
		//1.构建 excel 文件输入流对象
		String sFilePath = xlsFilePath ;
		InputStream is = new FileInputStream(sFilePath);
		//2.声明工作簿对象
		Workbook rwb = Workbook.getWorkbook(is) ;
		//3.获得工作簿中工作表的个数，对应于一个 excel 中的工作表个数
		rwb.getNumberOfSheets();	//一般只用第一个 sheet
	    //---------------------------------------------
	    //如下内容需要根据excel模板以及excel表进行相应的修改
		String theData = "" ;	//最后用于插入数据库表语句 insert 的值
		String S_Data = "" ;
		Sheet oFirstSheet = rwb.getSheet(0);	//使用索引形式获取第一个工作表，也可以使用 rwb.getSheet(sheetName);其中 sheetName 表示的是工作表的名称
		System.out.println("工作表名称："+oFirstSheet.getName());
		int rows = oFirstSheet.getRows();	//获取工作表的总行数
		int columns = oFirstSheet.getColumns();	//获取工作表的总列数
		System.out.println("工作表总行数："+rows+"\n"+"工作表总列数："+columns);
		/*
		//所有内容都做字符处理
		for(int i=1;i<rows;i++)	//遍历行：跳过模板中的第一行：模板中的第一行作为标题行
		{
			theData = "select cux.cux_urgent_item_board_s.nextval," ;
			for(int j=0;j<columns;j++)	//遍历列
			{
				Cell oCell = oFirstSheet.getCell(j,i);    //需要注意的是这里的 getCell 方法的参数，第一个是指定第几列，第二个参数才是指定第几行
				theData += "'"+oCell.getContents()+"',";		  //将单元格内容提取、拼接至 theData
			}
			theData += "'123456',";	//初始密码为 123456
			theData = theData.substring(0,theData.length() - 1);	//获得了 excel 值
			theData += " from dual union all " ;
			System.out.println("表格行数据的逐个解析："+theData);
			S_Data += theData ;
		}
		S_Data = S_Data.substring(0,S_Data.length()-10);	//获得了 excel 的值，并拼接为字符串，类似于 ('楚留香','chuliuxiang'),('胡铁花','hutiehua')
		
		System.out.println("表格总数据："+S_Data);
		
		 //******************************************************************
	    //下面需要将theData写入数据库，这里需要根据写入数据表字段的需求进行修改
	    //******************************************************************
	    //1.构建数据库处理对象
		//Connection co = getConnection();
		DbUtil db = new DbUtil();
		db.DbUtil();
		Connection con = db.getCon();
		
	   
		//2.构建完整的 insert 语句
		String sql = "insert into cux.cux_urgent_item_board(urgent_id,line_num,wip_name,wip_complete_date,item_num,item_desc,per_unit_qty,required_qty,released_qty,due_out_qty,due_del_qty,due_qc_qty,pr_reply,product_line_time) values "+S_Data ;
		System.out.println(sql);
		
		PreparedStatement ps;
		int rs = 0 ;
		String result = "Error" ;
		try {
			ps = con.prepareStatement(sql);
			rs = ps.executeUpdate() ;
			if(rs >= 0)
			{
				result = "Success" ;
			}
		} catch (SQLException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		
		
		
		try {
			db.closed();
			con.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		*/
		
		
		//修改拼接数据的逻辑，按行插入数据库：原因是序列 cux.cux_urgent_item_board_s.nextval 无法拼接
		//1.构建数据库对象
		DbUtil db = new DbUtil();
		db.DbUtil();
		Connection con = db.getCon();
		PreparedStatement ps = null ;
		long l_timestamp = System.currentTimeMillis() ;
		int rs = -1 ;
		String result = "Error" ;
		String sql = null ;
		//所有内容都做字符处理
		for(int i=1;i<rows;i++) {//模板中的第一行作为标题行：下标跳过 0 
			sql = null ;
			theData = "(cux.cux_urgent_item_board_s.nextval," ;
			for(int j=0;j<columns;j++) {
				Cell oCell = oFirstSheet.getCell(j,i);	//需要注意的是这个里的 getCell 方法的参数，第一个是指定第几列，第二个参数才是指定第几行
				theData += "'"+oCell.getContents()+"',";
				//System.out.print(theData+",\t");
				
			}
			theData = theData.substring(0, theData.length()-1)+ ",'" +String.valueOf(l_timestamp) +"')" ;
			System.out.println(theData);//换行
			//sql = "insert into cux.cux_urgent_item_board(urgent_id,line_num,wip_name,wip_complete_date,item_num,item_desc,per_unit_qty,required_qty,released_qty,due_out_qty,due_del_qty,due_qc_qty,pr_reply,product_line_time,attribute2,attribute1) values"+theData ;
			sql = "insert into cux.cux_urgent_item_board(urgent_id,line_num,wip_name,wip_complete_date,item_num,item_desc,per_unit_qty,required_qty,released_qty,due_out_qty,due_del_qty,due_qc_qty,pr_reply,product_line_time,attribute1) values"+theData ;
			System.out.println("hdl:"+sql);
			try {
				ps = con.prepareStatement(sql) ;
				rs = ps.executeUpdate();	
				if(rs >= 0) {
					result = "Success" ;
					System.out.println("表插入成功！");
				}else {
					System.out.println("表插入失败！");
				}
				
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				System.out.println("插入出现了异常："+e.getMessage());
			}
		}
		
		//关闭数据库连接
		try {
			db.closed();
			con.close();
			ps.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
		
		
		
		
		return result ;
	}
	
	
//	public Connection getConnection()
//	{
//		Connection conn = null ;
//		try {
//			Class.forName("oracle.jdbc.driver.OracleDriver") ;
//			System.out.println("数据库驱动加载成功！");
//			String url="jdbc:oracle:thin:@192.168.10.5:1571:UAT" ;	//获取连接的 URL
//			String user = "apps" ;	//用户名
//			String password = "apps" ;	//密码
//			conn = DriverManager.getConnection(url,user,password) ;	//获取数据库连接
//			if(conn != null)
//			{
//				System.out.println("成功的与 Oracle 数据库建立连接！");
//			}
//		} catch (ClassNotFoundException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		} catch (SQLException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//		return conn ;
//	}
}
