package com.sarvatra.masterdataservice.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.sarvatra.masterdataservice.model.CheckColumnValueRequest;
import com.sarvatra.masterdataservice.model.RestResponse;
import com.sarvatra.masterdataservice.service.CommonQueryService;
import com.sarvatra.masterdataservice.service.MasterDataService;

@RestController
public class MasterDataController {

	@Autowired
	private MasterDataService masterDataService;

	@Autowired
	private CommonQueryService commonQueryService;

	@PostMapping(value ="/get-all-states")
	public RestResponse getAllStates() {
		return commonQueryService.getAllStates();
	}

	@PostMapping(value ="/get-districts")
	public RestResponse getDistrictByStateId(@RequestBody Map<String, String> request) {
		return commonQueryService.getDistrictByStateId(request.get("stateId"));
	}

	@PostMapping(value= {"/check-exists"})
	public RestResponse checkMasterData(@RequestBody CheckColumnValueRequest request) {
		return masterDataService.checkByColumnName(request.getConfigName(), request.getContainerName(), request.getPropertyName(), request.getPropertyValue());
	}

	@PostMapping(value= {"/fetch-card-block-reasons"})
	public RestResponse fetchCardBlockReasons() {
		return masterDataService.fetchCardBlockReasons();
	}

}
