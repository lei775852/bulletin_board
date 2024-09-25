package com.giec.pack5;

import com.giec.pack.DbUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;

public class SimpleUrgentItemsList extends Thread {
	public SimpleUrgentItemsList() {
		
	}
	
	public synchronized ArrayList<SimpleUrgentItems> getList(Integer offset,Integer pagesize)
	{
		//准备一个容器来储存数据
		ArrayList<SimpleUrgentItems> list = new ArrayList<SimpleUrgentItems>();
		//连接数据库
		DbUtil db = new DbUtil() ;
		Connection conn = null ;
		PreparedStatement ps = null ;
		ResultSet rs = null ;
		
		
		conn = db.getCon() ;
        String sql = "select * from (select rownum rn, t1.* from apps.Cux_Urgent_Items_V t1) where 1 = 1 and rn > ? and rn <= ?";
		try {
			System.out.println("到这了....1");
			ps = conn.prepareStatement(sql) ;
			ps.setInt(1, pagesize*(offset-1));
			ps.setInt(2, pagesize*offset);
			rs = ps.executeQuery() ;
			System.out.println("到这了....2");
			System.out.println("范围："+pagesize*(offset-1)+"——》"+pagesize*offset);
			while(rs.next()) {
				String warehouse_keeper = rs.getString("warehouse_keeper") ;
				String priority_level = rs.getString("priority_level") ;
				String item_code = rs.getString("item_code") ;
				String item_desc = rs.getString("item_desc") ;
				String delivery_num = rs.getString("delivery_num") ;
				String vendor_name = rs.getString("vendor_name") ;
				Integer received_qty = rs.getInt("received_qty") ;
				Date received_date = rs.getDate("received_date") ;
				Integer accepted_qty = rs.getInt("accepted_qty") ;
				Integer rejected_qty = rs.getInt("rejected_qty") ;
				Date checked_date = rs.getDate("checked_date") ;
				String item_status = rs.getString("item_status") ;
				
				SimpleUrgentItems simpleUI = new SimpleUrgentItems(warehouse_keeper,priority_level,item_code,item_desc,
												delivery_num,vendor_name,received_qty,received_date,accepted_qty,
												rejected_qty,checked_date,item_status) ;
				list.add(simpleUI) ;
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			try {
				conn.close();
				db.closed();
				ps.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} 
		}
		
		
		
		return list ;
	}
	
	public int param1 = 1 ;
	public int param2 = 26 ;
	private int tickets = 100 ;
	
	public void run() {
		
//		while(true) {
//			if(tickets > 0)
//			{
//				System.out.println(Thread.currentThread().getName()+" is aling ticket "+tickets--);
//			}
//		}
		getList(param1,param2);
	}
	
	//获取总的记录数
	/*private*/public synchronized int getTotalCount()
	{
		DbUtil db = new DbUtil();
		Connection conn = null ;
		PreparedStatement statement = null ;
		ResultSet resultSet = null ;
		int totalCount = 0 ;
		
		
		try {
			conn = db.getCon() ;
            String sql = "select count(*) from apps.Cux_Urgent_Items_V";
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
				conn.close();
				db.closed();
				statement.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} 
		}
		
		return totalCount ;
	}
	
}
