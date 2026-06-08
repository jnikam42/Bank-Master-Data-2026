package com.sarvatra.masterdataservice.service;

import com.sarvatra.masterdataservice.controller.CommonQueryResolver;
import com.sarvatra.masterdataservice.helper.Constants;
import com.sarvatra.masterdataservice.model.RestResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;
import org.springframework.stereotype.Component;

@Component(Constants.CARD_TYPE_CACHE_NAME)
public class CardTypeCacheRefresher implements CacheRefreshDB {

    @Autowired
    private CacheManager cacheManager;

    @Autowired
    private CommonQueryResolver commonQueryResolver;

    @Override
    public RestResponse refresh() {
        Cache cache = cacheManager.getCache(Constants.CARD_TYPE_CACHE_NAME);
        if (cache != null) cache.clear();
        commonQueryResolver.getAllCardTypes();
        return RestResponse.setResponse("000", "Card type cache refreshed");
    }
}
