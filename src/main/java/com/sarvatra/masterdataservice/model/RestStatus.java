package com.sarvatra.masterdataservice.model;

public class RestStatus {
	private String responseCode ="000";
	private String responseMessage="success";
	private String tranRefId;

	public RestStatus(String responseCode, String responseMessage, String tranRefId) {
		this.responseCode = responseCode;
		this.responseMessage = responseMessage;
		this.tranRefId = tranRefId;
	}

	public RestStatus() {
		super();
	}

	public String getResponseCode() {
		return responseCode;
	}
	public void setResponseCode(String responseCode) {
		this.responseCode = responseCode;
	}
	public String getResponseMessage() {
		return responseMessage;
	}
	public void setResponseMessage(String responseMessage) {
		this.responseMessage = responseMessage;
	}
	public String getTranRefId() {
		return tranRefId;
	}
	public void setTranRefId(String tranRefId) {
		this.tranRefId = tranRefId;
	}


}
