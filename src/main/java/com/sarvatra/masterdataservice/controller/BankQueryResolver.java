package com.sarvatra.masterdataservice.controller;

import java.util.List;

import com.sarvatra.masterdataservice.helper.Constants;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RestController;

import com.sarvatra.masterdataservice.model.BankMasterResponse;
import com.sarvatra.masterdataservice.model.SmtBankMaster;
import com.sarvatra.masterdataservice.repository.BankRepository;

@Component
@RestController
public class BankQueryResolver {

	@Autowired
	private BankRepository bankRepository;

	@QueryMapping
	@Cacheable(value = Constants.BANK_DETAILS_CACHE_NAME)
	public BankMasterResponse getAllBanks() {
		List<SmtBankMaster> all = bankRepository.findAll();
		return new BankMasterResponse(all);
	}

	@QueryMapping
	@Cacheable(value = Constants.BANK_ID_CACHE_NAME , key = "#id")
	public SmtBankMaster getByBankId(@Argument int id) {
		return bankRepository.findById(id).orElseThrow(() -> new RuntimeException("Bank not found with ID: " + id));

	}
	
	@QueryMapping
	@Cacheable(value = Constants.BANK_SHORT_CODE_CACHE_NAME , key = "#shortCode")
	public SmtBankMaster getByShortName(@Argument String shortCode) {
		return bankRepository.findByShortName(shortCode);

	}

}
