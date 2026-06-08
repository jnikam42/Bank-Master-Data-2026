package com.sarvatra.masterdataservice.model;

import java.util.List;

public class BankMasterResponse extends RestResponse  {

	private List<SmtBankMaster> banks;
	
	public BankMasterResponse(List<SmtBankMaster> banks) {
		super();
		this.banks = banks;
	}

	public List<SmtBankMaster> getBanks() {
		return banks;
	}

	public void setBanks(List<SmtBankMaster> banks) {
		this.banks = banks;
	}
	
}
