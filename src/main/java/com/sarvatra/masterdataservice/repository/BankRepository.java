package com.sarvatra.masterdataservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sarvatra.masterdataservice.model.SmtBankMaster;

public interface BankRepository extends JpaRepository<SmtBankMaster, Integer> {
	SmtBankMaster findByShortName(String shortCode);
}
