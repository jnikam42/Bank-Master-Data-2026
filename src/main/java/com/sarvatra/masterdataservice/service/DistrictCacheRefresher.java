package com.sarvatra.masterdataservice.service;

import com.sarvatra.masterdataservice.controller.CommonQueryResolver;
import com.sarvatra.masterdataservice.helper.Constants;
import com.sarvatra.masterdataservice.model.RestResponse;
import com.sarvatra.masterdataservice.model.StateResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;
import org.springframework.stereotype.Component;

@Component(Constants.DISTRICT_CACHE_NAME)
public class DistrictCacheRefresher implements CacheRefreshDB {

    @Autowired
    private CacheManager cacheManager;

    @Autowired
    private CommonQueryResolver commonQueryResolver;

    @Override
    public RestResponse refresh() {
        Cache cache = cacheManager.getCache(Constants.DISTRICT_CACHE_NAME);
        if (cache != null) cache.clear();
        StateResponse allStates = commonQueryResolver.getAllStates();
        allStates.getStates().forEach(state -> {
            commonQueryResolver.getDistrictByStateId(state.getId());
        });

        return RestResponse.setResponse("000", "District cache refreshed");
    }
}
