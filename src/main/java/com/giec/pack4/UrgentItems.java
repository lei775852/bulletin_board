package com.giec.pack4;

import java.util.Date;

public class UrgentItems {
	private Integer seq_num ;
	private String warehouse_keeper ;
	private String priority_level ;
	private String item_code ;
	private String item_desc ;
	private String delivery_num ;
	private String vendor_name ;
	private Integer received_qty ;
	//private Date received_date ;
	private String received_date ;
	public String getReceived_date() {
		return received_date;
	}
	public void setReceived_date(String received_date) {
		this.received_date = received_date;
	}

	private Integer accepted_qty ;
	private Integer rejected_qty ;
	//private Date checked_date ;
	private String checked_date ;
	public String getChecked_date() {
		return checked_date;
	}
	public void setChecked_date(String checked_date) {
		this.checked_date = checked_date;
	}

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
//	public Date getReceived_date() {
//		return received_date;
//	}
//	public void setReceived_date(Date received_date) {
//		this.received_date = received_date;
//	}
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
//	public Date getChecked_date() {
//		return checked_date;
//	}
//	public void setChecked_date(Date checked_date) {
//		this.checked_date = checked_date;
//	}
	public String getItem_status() {
		return item_status;
	}
	public void setItem_status(String item_status) {
		this.item_status = item_status;
	}
	
	/*
	public UrgentItems(String warehouse_keeper2, String priority_level2, String item_code2, String item_desc2,
			String delivery_num2, String vendor_name2, Integer received_qty2, java.util.Date received_date2,
			Integer accepted_qty2, Integer rejected_qty2, java.util.Date checked_date2, String item_status2) {
		// TODO Auto-generated constructor stub
		this.warehouse_keeper = warehouse_keeper2 ;
		this.priority_level = priority_level2 ;
		this.item_code = item_code2 ;
		this.item_desc = item_desc2 ;
		this.delivery_num = delivery_num2 ;
		this.vendor_name= vendor_name2 ;
		this.received_qty = received_qty2 ;
		this.received_date = received_date2 ;
		this.accepted_qty = accepted_qty2 ;
		this.rejected_qty = rejected_qty2 ;
		this.checked_date = checked_date2 ;
		this.item_status = item_status2 ;
	}
	*/
	public UrgentItems(Integer seq_num,String warehouse_keeper2, String priority_level2, String item_code2, String item_desc2,
			String delivery_num2, String vendor_name2, Integer received_qty2, String received_date2,
			Integer accepted_qty2, Integer rejected_qty2, String checked_date2, String item_status2) {
		// TODO Auto-generated constructor stub
		this.seq_num = seq_num;
		this.warehouse_keeper = warehouse_keeper2 ;
		this.priority_level = priority_level2 ;
		this.item_code = item_code2 ;
		this.item_desc = item_desc2 ;
		this.delivery_num = delivery_num2 ;
		this.vendor_name= vendor_name2 ;
		this.received_qty = received_qty2 ;
		this.received_date = received_date2 ;
		this.accepted_qty = accepted_qty2 ;
		this.rejected_qty = rejected_qty2 ;
		this.checked_date = checked_date2 ;
		this.item_status = item_status2 ;
	}
}
