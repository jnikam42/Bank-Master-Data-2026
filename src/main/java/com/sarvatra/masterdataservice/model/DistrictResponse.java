package com.sarvatra.masterdataservice.model;

import org.springframework.web.bind.annotation.ResponseStatus;

import java.util.List;

public class DistrictResponse  extends RestResponse {

    private String stateId;
    private List<District> districts;

    public String getStateId() {
        return stateId;
    }

    public void setStateId(String stateId) {
        this.stateId = stateId;
    }

    public List<District> getDistricts() {
        return districts;
    }

    public void setDistricts(List<District> districts) {
        this.districts = districts;
    }
}
