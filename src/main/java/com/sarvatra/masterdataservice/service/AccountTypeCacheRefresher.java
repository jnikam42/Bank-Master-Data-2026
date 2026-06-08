package com.sarvatra.masterdataservice.service;

import com.sarvatra.masterdataservice.controller.CommonQueryResolver;
import com.sarvatra.masterdataservice.helper.Constants;
import com.sarvatra.masterdataservice.model.RestResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;

@Component(Constants.ACCOUNT_CACHE_NAME)
public class AccountTypeCacheRefresher implements CacheRefreshDB {

    @Autowired
    private CacheManager cacheManager;

    @Autowired
    private CommonQueryResolver commonQueryResolver;

    @Override
    public RestResponse refresh() {
        Cache cache = cacheManager.getCache(Constants.ACCOUNT_CACHE_NAME);
        if (cache != null) cache.clear();
        commonQueryResolver.getAllAccountTypes();
        return RestResponse.setResponse("000", "Account type cache refreshed");
    }
}
