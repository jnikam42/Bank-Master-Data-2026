package com.sarvatra.masterdataservice.model;

public class ValueExistsResponse extends RestResponse{
	
	 private boolean exists;

	public boolean isExists() {
		return exists;
	}

	public void setExists(boolean exists) {
		this.exists = exists;
	}
	 
}
