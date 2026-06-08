package com.sarvatra.masterdataservice.db.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = SmtCardTypeMaster.SMT_CARD_TYPE_MASTER)
public class SmtCardTypeMaster {
	static final String SMT_CARD_TYPE_MASTER = "smt_card_type_master";
	private static final String DESCRIPTION = "description";
	private static final String TYPE_ID = "type_id";
	private static final String CARD_TYPE = "card_type";
	private static final String CHAR = "char";
	private static final String DISPLAY_NAME = "DISPLAY_NAME";
	private static final String MONTH_VALIDITY = "MONTH_VALIDITY";
	private static final String FILE_NAME_INFIX = "FILE_NAME_INFIX";
	private static final String GROUP_TYPE = "GROUP_TYPE";
	private static final String ACCOUNT_TYPE = "ACCOUNT_TYPE";
	
	@Id
	@Column(name = CARD_TYPE, columnDefinition = CHAR, length = 1)
	private String cardTypeShortCode;
	
	@Column(name = TYPE_ID)
	private Integer id;
	
	@Column(name = DESCRIPTION, length = 50)
	private String description;
	
	@Column(name = DISPLAY_NAME, length = 20)
	private String displayName;
	
	@Column(name = FILE_NAME_INFIX)
	private String fileNameInfix;
	
	@Column(name = MONTH_VALIDITY)
	private Integer monthValidity;
	
	@Column(name = GROUP_TYPE, length = 20)
	private String groupType;
	
	@Column(name = ACCOUNT_TYPE, length = 1)
	private String accountType;
	
	public String getCardTypeShortCode() {
		return cardTypeShortCode;
	}
	
	public void setCardTypeShortCode(String cardTypeShortCode) {
		this.cardTypeShortCode = cardTypeShortCode;
	}
	
	public Integer getId() {
		return id;
	}
	
	public void setId(Integer id) {
		this.id = id;
	}
	
	public String getDescription() {
		return description;
	}
	
	public void setDescription(String description) {
		this.description = description;
	}
	
	public String getDisplayName() {
		return displayName;
	}
	
	public void setDisplayName(String displayName) {
		this.displayName = displayName;
	}
	
	public String getFileNameInfix() {
		return fileNameInfix;
	}
	
	public void setFileNameInfix(String fileNameInfix) {
		this.fileNameInfix = fileNameInfix;
	}
	public Integer getMonthValidity() {
		return monthValidity;
	}
	
	public void setMonthValidity(Integer monthValidity) {
		this.monthValidity = monthValidity;
	}
	
	public String getGroupType() {
		return groupType;
	}
	
	public void setGroupType(String groupType) {
		this.groupType = groupType;
	}

	public String getAccountType() {
		return accountType;
	}

	public void setAccountType(String accountType) {
		this.accountType = accountType;
	}
}
