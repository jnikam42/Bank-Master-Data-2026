package com.sarvatra.masterdataservice.service;

import com.sarvatra.masterdataservice.controller.BankQueryResolver;
import com.sarvatra.masterdataservice.helper.Constants;
import com.sarvatra.masterdataservice.model.BankMasterResponse;
import com.sarvatra.masterdataservice.model.RestResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;
import org.springframework.stereotype.Component;

@Component(Constants.BANK_DETAILS_CACHE_NAME)
public class BankCacheRefresher implements CacheRefreshDB {

    private static final String[] BANK_CACHES = {
        Constants.BANK_DETAILS_CACHE_NAME,
        Constants.BANK_ID_CACHE_NAME,
        Constants.BANK_SHORT_CODE_CACHE_NAME
    };

    @Autowired
    private CacheManager cacheManager;

    @Autowired
    private BankQueryResolver bankQueryResolver;

    @Override
    public RestResponse refresh() {
        for (String cacheName : BANK_CACHES) {
            Cache cache = cacheManager.getCache(cacheName);
            if (cache != null) cache.clear();
        }

        BankMasterResponse response = bankQueryResolver.getAllBanks();
        response.getBanks().forEach(bank -> {
            bankQueryResolver.getByBankId(bank.getId());
            bankQueryResolver.getByShortName(bank.getShortName());
        });

        return RestResponse.setResponse("000", "Bank cache refreshed");
    }
}
