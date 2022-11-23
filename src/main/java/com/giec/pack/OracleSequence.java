package com.giec.pack;

import javax.sql.DataSource;


public class OracleSequence {
	private static DataSource ds = null ;
	//静态初始化一个数据源
	static {
		if(ds == null)
		{
			//String sql="insert into wf_hxinxi (oid,zsnumber,sortinfo,address,dateinfo)values(SEQ_SYSTEMADD.Nextval,'"+hxinxiVO.getZsnumber()+"','"+hxinxiVO.getSortinfo()+"','"+hw+"','"+hxinxiVO.getDateinfo()+"')";
			
		}
	}
}
