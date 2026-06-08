package com.sarvatra.masterdataservice.repository;

import com.sarvatra.masterdataservice.db.model.SmtCardVendorMaster;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SmtCardVendorMasterRepo extends JpaRepository<SmtCardVendorMaster, Integer> {

}
