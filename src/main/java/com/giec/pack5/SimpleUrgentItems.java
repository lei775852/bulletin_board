package com.giec.pack5;

import java.util.Date;

public class SimpleUrgentItems {
	private Integer seq_num ;
	private String warehouse_keeper ;
	private String priority_level ;
	private String item_code ;
	private String item_desc ;
	private String delivery_num ;
	private String vendor_name ;
	private Integer received_qty ;
	private Date received_date ;
	private Integer accepted_qty ;
	private Integer rejected_qty ;
	private Date checked_date ;
	private String item_status ;
	public Integer getSeq_num() {
		return seq_num;
	}
	public void setSeq_num(Integer seq_num) {
		this.seq_num = seq_num;
	}
	public String getWarehouse_keeper() {
		return warehouse_keeper;
	}
	public void setWarehouse_keeper(String warehouse_keeper) {
		this.warehouse_keeper = warehouse_keeper;
	}
	public String getPriority_level() {
		return priority_level;
	}
	public void setPriority_level(String priority_level) {
		this.priority_level = priority_level;
	}
	public String getItem_code() {
		return item_code;
	}
	public void setItem_code(String item_code) {
		this.item_code = item_code;
	}
	public String getItem_desc() {
		return item_desc;
	}
	public void setItem_desc(String item_desc) {
		this.item_desc = item_desc;
	}
	public String getDelivery_num() {
		return delivery_num;
	}
	public void setDelivery_num(String delivery_num) {
		this.delivery_num = delivery_num;
	}
	public String getVendor_name() {
		return vendor_name;
	}
	public void setVendor_name(String vendor_name) {
		this.vendor_name = vendor_name;
	}
	public Integer getReceived_qty() {
		return received_qty;
	}
	public void setReceived_qty(Integer received_qty) {
		this.received_qty = received_qty;
	}
	public Date getReceived_date() {
		return received_date;
	}
	public void setReceived_date(Date received_date) {
		this.received_date = received_date;
	}
	public Integer getAccepted_qty() {
		return accepted_qty;
	}
	public void setAccepted_qty(Integer accepted_qty) {
		this.accepted_qty = accepted_qty;
	}
	public Integer getRejected_qty() {
		return rejected_qty;
	}
	public void setRejected_qty(Integer rejected_qty) {
		this.rejected_qty = rejected_qty;
	}
	public Date getChecked_date() {
		return checked_date;
	}
	public void setChecked_date(Date checked_date) {
		this.checked_date = checked_date;
	}
	public String getItem_status() {
		return item_status;
	}
	public void setItem_status(String item_status) {
		this.item_status = item_status;
	}
	
	public SimpleUrgentItems(String warehouse_keeper,String priority_level,String item_code,String item_desc,
			String delivery_num,String vendor_name,Integer received_qty,Date received_date,Integer accepted_qty,
			Integer rejected_qty,Date checked_date,String item_status) {
		this.warehouse_keeper = warehouse_keeper ;
		this.priority_level = priority_level ;
		this.item_code = item_code ;
		this.item_desc = item_desc ;
		this.delivery_num = delivery_num ;
		this.vendor_name = vendor_name ;
		this.received_qty = received_qty ;
		this.received_date = received_date ;
		this.accepted_qty = accepted_qty ;
		this.rejected_qty = rejected_qty ;
		this.checked_date = checked_date ;
		this.item_status = item_status ;
		
	}
	
	
}
