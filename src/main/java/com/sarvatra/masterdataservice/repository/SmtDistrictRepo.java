package com.sarvatra.masterdataservice.repository;

import com.sarvatra.masterdataservice.db.model.SmtDistrict;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SmtDistrictRepo extends JpaRepository<SmtDistrict,Integer> {

    @Query("SELECT e FROM SmtDistrict e where e.state=:state")
    List<SmtDistrict> findByStateId(Integer state);
}
