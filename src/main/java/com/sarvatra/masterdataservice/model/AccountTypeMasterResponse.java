package com.sarvatra.masterdataservice.model;

import java.util.List;

public class AccountTypeMasterResponse extends RestResponse{
	public AccountTypeMasterResponse(List<AccountTypeMaster> accTypes) {
		super();
		this.accTypes = accTypes;
	}
	public AccountTypeMasterResponse() {}


	private List<AccountTypeMaster> accTypes;

	public List<AccountTypeMaster> getAccTypes() {
		return accTypes;
	}

	public void setAccTypes(List<AccountTypeMaster> accTypes) {
		this.accTypes = accTypes;
	}
}