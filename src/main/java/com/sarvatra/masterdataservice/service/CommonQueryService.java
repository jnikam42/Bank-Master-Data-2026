package com.sarvatra.masterdataservice.service;

import com.sarvatra.masterdataservice.model.*;

public interface CommonQueryService {
    CardVendorResponse getAllCardVendors();
    AccountTypeMasterResponse getAllAccountTypes();
    StateResponse getAllStates();
    DistrictResponse getDistrictByStateId(String stateId);
    AccountTypeMasterResponse getAllAccountTypes(String client, String cardId);
    CardTypeResponse getAllCardTypes();
}
