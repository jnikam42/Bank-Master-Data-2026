package com.sarvatra.masterdataservice.repository;

import com.sarvatra.masterdataservice.db.model.SmtState;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SmtStatesRepo extends JpaRepository<SmtState, Integer> {
}