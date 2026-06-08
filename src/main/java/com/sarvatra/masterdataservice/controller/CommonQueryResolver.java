package com.sarvatra.masterdataservice.controller;

import com.sarvatra.masterdataservice.model.*;
import com.sarvatra.masterdataservice.service.CommonQueryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RestController;

@Component
@RestController
public class CommonQueryResolver {

	@Autowired
	private CommonQueryService commonQueryService;

	@QueryMapping
	public RestResponse getAllCardVendors() {
		return commonQueryService.getAllCardVendors();
	}

	@QueryMapping
	public AccountTypeMasterResponse getAllAccountTypes() {
		return commonQueryService.getAllAccountTypes();
	}

	@QueryMapping
	public AccountTypeMasterResponse getAllAccountTypesByCards(@Argument String client, @Argument String cardType) {
		return commonQueryService.getAllAccountTypes(client, cardType);
	}

	@QueryMapping
	public StateResponse getAllStates() {
		return commonQueryService.getAllStates();
	}

	@QueryMapping
	public DistrictResponse getDistrictByStateId(@Argument String stateId) {
		return commonQueryService.getDistrictByStateId(stateId);
	}

	@QueryMapping
	public CardTypeResponse getAllCardTypes(){
		return commonQueryService.getAllCardTypes();
	}
}
