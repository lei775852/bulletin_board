package com.giec.pack4;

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

	public UrgentItems(String COL1, String COL2, String COL3, String COL4, String COL5, String COL6,
					   String COL7, String COL8, String COL9, String COL10, String cqgz, String attribute4Category) {
		// TODO Auto-generated constructor stub
		this.COL1 = COL1;
		this.COL2 = COL2;
		this.COL3 = COL3;
		this.COL4 = COL4;
		this.COL5 = COL5;
		this.COL6 = COL6;
		this.COL7 = COL7;
		this.COL8 = COL8;
		this.COL9 = COL9;
		this.COL10 = COL10;
		this.cqgz = cqgz;
		this.attribute4_category = attribute4Category;
	}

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

	private String attribute4_category;
	public UrgentItems(Integer seq_num,String warehouse_keeper2, String priority_level2, String item_code2, String item_desc2,
			String delivery_num2, String vendor_name2, Integer received_qty2, String received_date2,
					   Integer accepted_qty2, Integer rejected_qty2, String checked_date2, String item_status2, String attribute4_category2) {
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
		this.attribute4_category = attribute4_category2;
	}

	public String getAttribute4_category() {
		return attribute4_category;
	}

	public void setAttribute4_category(String attribute4_category) {
		this.attribute4_category = attribute4_category;
	}

	private String COL1;
	private String COL2;
	private String COL3;
	private String COL4;
	private String COL5;
	private String COL6;
	private String COL7;
	private String COL8;
	private String COL9;
	private String COL10;
	private String cqgz;

	public String getCqgz() {
		return cqgz;
	}

	public void setCqgz(String cqgz) {
		this.cqgz = cqgz;
	}

	public String getCOL1() {
		return COL1;
	}

	public void setCOL1(String COL1) {
		this.COL1 = COL1;
	}

	public String getCOL2() {
		return COL2;
	}

	public void setCOL2(String COL2) {
		this.COL2 = COL2;
	}

	public String getCOL3() {
		return COL3;
	}

	public void setCOL3(String COL3) {
		this.COL3 = COL3;
	}

	public String getCOL4() {
		return COL4;
	}

	public void setCOL4(String COL4) {
		this.COL4 = COL4;
	}

	public String getCOL5() {
		return COL5;
	}

	public void setCOL5(String COL5) {
		this.COL5 = COL5;
	}

	public String getCOL6() {
		return COL6;
	}

	public void setCOL6(String COL6) {
		this.COL6 = COL6;
	}

	public String getCOL7() {
		return COL7;
	}

	public void setCOL7(String COL7) {
		this.COL7 = COL7;
	}

	public String getCOL8() {
		return COL8;
	}

	public void setCOL8(String COL8) {
		this.COL8 = COL8;
	}

	public String getCOL9() {
		return COL9;
	}

	public void setCOL9(String COL9) {
		this.COL9 = COL9;
	}

	public String getCOL10() {
		return COL10;
	}

	public void setCOL10(String COL10) {
		this.COL10 = COL10;
	}

}
