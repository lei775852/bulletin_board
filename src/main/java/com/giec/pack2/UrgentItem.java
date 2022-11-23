package com.giec.pack2;

public class UrgentItem {
	private Integer urgentId ;
	private Integer batchId ;
	private String lineNum ;
	private String wipName ;
	private String wipCompleteDate ;
	private String itemNum ;
	private String itemDesc;
	private String perUnitQty ;
	private String requiredQty ;
	private String releasedQty ;
	private String dueOutQty ;
	private String dueDelQty ;
	private String attribute2 ;
	public String getAttribute2() {
		return attribute2;
	}
	public void setAttribute2(String attribute2) {
		this.attribute2 = attribute2;
	}
	public String getDueDelQty() {
		return dueDelQty;
	}
	public void setDueDelQty(String dueDelQty) {
		this.dueDelQty = dueDelQty;
	}
	private String dueQcQty ;
	private String prReply ;
	private String productLineTime ;
	
	public UrgentItem()
	{
		
	}
	public UrgentItem(Integer urgentId,Integer batchId,String lineNum,String wipName,String wipCompleteDate,String itemNum,String itemDesc,String perUnitQty,String requiredQty,String releasedQty,String dueOutQty,String dueQcQty,String prReply,String productLineTime,String dueDelQty,String attribute2)
	{
		this.urgentId = urgentId ;
		this.batchId = batchId ;
		this.lineNum = lineNum ;
		this.wipName = wipName ;
		this.wipCompleteDate = wipCompleteDate ;
		this.itemNum = itemNum ;
		this.itemDesc = itemDesc ;
		this.perUnitQty = perUnitQty ;
		this.requiredQty = requiredQty ;
		this.releasedQty = releasedQty ;
		this.dueOutQty = dueOutQty ;
		
		this.dueQcQty = dueQcQty ;
		this.prReply = prReply;
		this.productLineTime = productLineTime ;
		this.dueDelQty = dueDelQty ;
		this.attribute2 = attribute2 ;
	}
	
	public Integer getUrgentId() {
		return urgentId;
	}
	public void setUrgentId(Integer urgentId) {
		this.urgentId = urgentId;
	}
	public Integer getBatchId() {
		return batchId;
	}
	public void setBatchId(Integer batchId) {
		this.batchId = batchId;
	}
	public String getLineNum() {
		return lineNum;
	}
	public void setLineNum(String lineNum) {
		this.lineNum = lineNum;
	}
	public String getWipName() {
		return wipName;
	}
	public void setWipName(String wipName) {
		this.wipName = wipName;
	}
	public String getWipCompleteDate() {
		return wipCompleteDate;
	}
	public void setWipCompleteDate(String wipCompleteDate) {
		this.wipCompleteDate = wipCompleteDate;
	}
	public String getItemNum() {
		return itemNum;
	}
	public void setItemNum(String itemNum) {
		this.itemNum = itemNum;
	}
	public String getItemDesc() {
		return itemDesc;
	}
	public void setItemDesc(String itemDesc) {
		this.itemDesc = itemDesc;
	}
	public String getPerUnitQty() {
		return perUnitQty;
	}
	public void setPerUnitQty(String perUnitQty) {
		this.perUnitQty = perUnitQty;
	}
	public String getRequiredQty() {
		return requiredQty;
	}
	public void setRequiredQty(String requiredQty) {
		this.requiredQty = requiredQty;
	}
	public String getReleasedQty() {
		return releasedQty;
	}
	public void setReleasedQty(String releasedQty) {
		this.releasedQty = releasedQty;
	}
	public String getDueOutQty() {
		return dueOutQty;
	}
	public void setDueOutQty(String dueOutQty) {
		this.dueOutQty = dueOutQty;
	}
	public String getDueQcQty() {
		return dueQcQty;
	}
	public void setDueQcQty(String dueQcQty) {
		this.dueQcQty = dueQcQty;
	}
	public String getPrReply() {
		return prReply;
	}
	public void setPrReply(String prReply) {
		this.prReply = prReply;
	}
	public String getProductLineTime() {
		return productLineTime;
	}
	public void setProductLineTime(String productLineTime) {
		this.productLineTime = productLineTime;
	}
	
}
