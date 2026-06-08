package com.sarvatra.masterdataservice.db.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = SmtAccountTypeMaster.SMT_ACCOUNT_TYPE_MASTER)
public class SmtAccountTypeMaster {
	static final String SMT_ACCOUNT_TYPE_MASTER = "SMT_ACCOUNT_TYPE_MASTER";
	private static final String ACC_TYPE = "ACC_TYPE";
	private static final String DESCRIPTION = "DESCRIPTION";
	
	@Id
	@Column(name = ACC_TYPE)
	private String accShortType; 
	
	@Column(name = DESCRIPTION)
	private String description;

	public String getAccShortType() {
		return accShortType;
	}

	public void setAccShortType(String accShortType) {
		this.accShortType = accShortType;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

}