package com.sarvatra.masterdataservice.model;

import org.springframework.http.HttpStatus;

public class RestResponse {
	private RestStatus responseStatus = new RestStatus();

	public RestStatus getResponseStatus() {
		return responseStatus;
	}

	public void setResponseStatus(RestStatus responseStatus) {
		this.responseStatus = responseStatus;
	}
	
	public static RestResponse setResponse(String responseCode, String responseMessage) {
		RestResponse response = new RestResponse();
		response.getResponseStatus().setResponseCode(responseCode);
		response.getResponseStatus().setResponseMessage(responseMessage);
		return response;
	}
	
	public static RestResponse setInternalServerError() {
		RestResponse response = new RestResponse();
		response.getResponseStatus().setResponseCode(String.valueOf(HttpStatus.INTERNAL_SERVER_ERROR.value()));
		response.getResponseStatus().setResponseMessage(HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase());
		return response;
	}
	public static RestResponse createSuccessResponse() {
		RestResponse response = new RestResponse();
		RestStatus responseStatus = new RestStatus();
		response.setResponseStatus(responseStatus);
		return response;
	}
}
