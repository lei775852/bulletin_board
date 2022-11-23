package com.giec.pack3;

import java.util.ArrayList;

public class PageInfo<T> {
	//当前页数据集合
	private ArrayList<T> list ;
	//当前是第几页
	private Integer pageNo ;
	//一共有多少页
	private Integer totalPage ;
	//一页有多少数据
	private Integer pageSize  ;
	
	public PageInfo() {
		
	}
	public PageInfo(Integer page_No,Integer page_Size)
	{
		this.pageNo = page_No ;
		this.pageSize = page_Size ;
	}
	public PageInfo(ArrayList<T> list,Integer pageNo,Integer totalPage,Integer pageSize)
	{
		this.list = list ;
		this.pageNo = pageNo ;
		this.totalPage = totalPage ;
		this.pageSize = pageSize ;
	}
	public ArrayList<T> getList() {
		return list;
	}
	public void setList(ArrayList<T> list) {
		this.list = list;
	}
	public Integer getPageNo() {
		return pageNo;
	}
	public void setPageNo(Integer pageNo) {
		this.pageNo = pageNo;
	}
	public Integer getTotalPage() {
		return totalPage;
	}
	public void setTotalPage(Integer totalPage) {
		this.totalPage = totalPage;
	}
	public Integer getPageSize() {
		return pageSize;
	}
	public void setPageSize(Integer pageSize) {
		this.pageSize = pageSize;
	}
	
	public String toString() {
		return "PageInfo{"+
				"list="+list+
				",pageNo="+pageNo+
				",totalPage="+totalPage+
				",pageSize="+pageSize+
				"}";
	}
}
