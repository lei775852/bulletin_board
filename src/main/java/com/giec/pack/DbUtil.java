package com.giec.pack;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DbUtil {
	private static Connection con ;
	private static String user = "apps" ;
	private static String className = "oracle.jdbc.driver.OracleDriver" ;
//	private static String password = "apps" ;
//	private static String url = "jdbc:oracle:thin:@192.168.10.5:1571:UAT" ;
//	private static String url = "jdbc:oracle:thin:@192.168.10.11:1571:GIECUAT" ;
	private static String url = "jdbc:oracle:thin:@192.168.10.6:1521:GIECPRD" ;
	private static String password = "giec2015apps" ;
	public static void main(String[] args)
	{
		DbUtil c = new DbUtil();
		c.DbUtil();
		Connection con = c.getCon();
		//String sql = "insert into cux.cux_text11(cul1) values(?)" ; //SEQ_SYSTEMADD.Nextval
		String str = "cux.cux_urgent_item_board_s.nextval" ;
		//String sql = "insert into cux.cux_text11(cul1) values(cux.cux_urgent_item_board_s.nextval)" ;
		String sql = "insert into cux.cux_text11(cul1) values("+str+")" ;
		try {
			PreparedStatement ps = con.prepareStatement(sql);
			//ps.setString(1, "1100100001");
			
			int result = ps.executeUpdate();
			System.out.println("表插入成功!"+result);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		c.closed();
	}
	
	public static void DbUtil()
	{
		try {
			Class.forName(className);
			System.out.println("加载数据库驱动成功！");
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			System.out.println("加载数据库驱动失败！");
			e.printStackTrace();
		}
	}
	
	public static Connection getCon()
	{
		DbUtil();
		try {
			con = DriverManager.getConnection(url,user,password);
			System.out.println("创建数据库连接成功！");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			System.out.println(con);
			System.out.println("创建数据库连接失败！");
			con = null ;
			e.printStackTrace();
		}
		return con ;
	}
	
	public static void closed()
	{
		if(con !=null)
		{
			try {
				con.close();
				System.out.println("数据库关闭成功！");
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				System.out.println("关闭 con 对象失败！");
				e.printStackTrace();
			}
		}
	}
}
