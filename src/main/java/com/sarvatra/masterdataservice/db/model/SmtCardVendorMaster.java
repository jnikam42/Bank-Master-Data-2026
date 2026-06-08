package com.sarvatra.masterdataservice.db.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = SmtCardVendorMaster.SMT_CARD_VENDOR_MASTER)
public class SmtCardVendorMaster {
	static final String SMT_CARD_VENDOR_MASTER = "SMT_CARD_VENDOR_MASTER";
	private static final String VNID="VNID";
	private static final String VENDOR_NAME = "NAME";
	private static final String FORMAT_TYPE ="FORMAT_TYPE";
	private static final String CHAR = "char";
	
	@Id
	@Column(name = VNID)
	private Integer vnid;
	
	@Column(name = VENDOR_NAME)
	private String vendorName;
	
	@Column(name = FORMAT_TYPE ,columnDefinition = CHAR, length = 1)
	private String formatType;

	public Integer getVnid() {
		return vnid;
	}

	public void setVnid(Integer vnid) {
		this.vnid = vnid;
	}

	public String getVendorName() {
		return vendorName;
	}

	public void setVendorName(String vendorName) {
		this.vendorName = vendorName;
	}

	public String getFormatType() {
		return formatType;
	}

	public void setFormatType(String formatType) {
		this.formatType = formatType;
	}
	
}
