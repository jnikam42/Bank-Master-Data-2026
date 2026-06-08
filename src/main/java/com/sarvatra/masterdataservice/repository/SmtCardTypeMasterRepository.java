package com.sarvatra.masterdataservice.repository;

import com.sarvatra.masterdataservice.db.model.SmtCardTypeMaster;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SmtCardTypeMasterRepository extends JpaRepository<SmtCardTypeMaster, String> {

}