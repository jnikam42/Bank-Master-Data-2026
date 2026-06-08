package com.sarvatra.masterdataservice.repository;

import com.sarvatra.masterdataservice.db.model.SmtAccountTypeMaster;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SmtAccountTypeMasterRepo extends JpaRepository<SmtAccountTypeMaster, String> {

}
