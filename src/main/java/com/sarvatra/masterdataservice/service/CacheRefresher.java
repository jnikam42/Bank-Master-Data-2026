package com.sarvatra.masterdataservice.service;

import com.sarvatra.masterdataservice.controller.BankQueryResolver;
import com.sarvatra.masterdataservice.controller.CommonQueryResolver;
import com.sarvatra.masterdataservice.helper.Constants;
import com.sarvatra.masterdataservice.helper.LogAdaptor;
import com.sarvatra.masterdataservice.helper.LoggerUtil;
import com.sarvatra.masterdataservice.model.BankMasterResponse;
import com.sarvatra.masterdataservice.model.RestResponse;
import com.sarvatra.masterdataservice.model.StateResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;
import org.springframework.stereotype.Component;

@Component
public class CacheRefresher {

    public static final LogAdaptor LOG = LoggerUtil.getLogger("CacheRefresher");
    private final BankQueryResolver bankQueryResolver;
    private final CommonQueryResolver commonQueryResolver;
    private final CacheManager cacheManager;
    private final String [] BANK_CACHE_ARRAY = {Constants.BANK_DETAILS_CACHE_NAME, Constants.BANK_ID_CACHE_NAME, Constants.BANK_SHORT_CODE_CACHE_NAME};


    @Autowired
    public CacheRefresher(CacheManager cacheManager, CommonQueryResolver commonQueryResolver, BankQueryResolver bankQueryResolver) {
        this.cacheManager = cacheManager;
        this.commonQueryResolver = commonQueryResolver;
        this.bankQueryResolver = bankQueryResolver;
    }

    public RestResponse refreshCacheByName(String cacheName) {
        try {
            switch (cacheName) {
                case Constants.BANK_DETAILS_CACHE_NAME:
                    clearCache(cacheName);
                    refreshBankCache();
                    return RestResponse.setResponse("000", "Bank cache refreshed");
                case Constants.STATES_CACHE_NAME:
                    clearCache(cacheName);
                    refreshStateCache();
                    return RestResponse.setResponse("000", "State cache refreshed");
                case Constants.DISTRICT_CACHE_NAME:
                    clearCache(cacheName);
                    refreshDistrictCache();
                    return RestResponse.setResponse("000", "District cache refreshed");
                case Constants.CARD_VENDOR_CACHE_NAME:
                    clearCache(cacheName);
                    refreshCardVendorCache();
                    return RestResponse.setResponse("000", "Card vendor cache refreshed");
                case Constants.ACCOUNT_CACHE_NAME:
                    clearCache(cacheName);
                    refreshAccountTypeCache();
                    return RestResponse.setResponse("000", "Account type cache refreshed");
                case  Constants.CARD_TYPE_CACHE_NAME:
                    clearCache(cacheName);
                    refreshCardTypeCache();
                    return RestResponse.setResponse("000", "Card type cache refreshed");
                default:
                    return RestResponse.setResponse("999", "Unknown cache name: " + cacheName);
            }
        } catch (Exception e) {
            LOG.error("Error refreshing cache [" + cacheName + "]", e);
            return RestResponse.setResponse("751", "Error refreshing cache: " + cacheName);
        }
    }


    private void clearCache(String cacheName) {
        Cache cache = cacheManager.getCache(cacheName);
        if (cacheName.equals(Constants.BANK_DETAILS_CACHE_NAME)){
            clearBankCacheCache();
            return;
        }
        if (cache != null) {
            cache.clear();
            LOG.info("Cleared cache: "+ cacheName );
        } else {
            LOG.warn("Cache not found: "+ cacheName);
        }
    }

    private void clearBankCacheCache() {
        for (String cacheName : BANK_CACHE_ARRAY){
            Cache cache = cacheManager.getCache(cacheName);
            if (cache != null) {
                cache.clear();
                LOG.info("Cleared cache: "+ cacheName );
            } else {
                LOG.warn("Cache not found: "+ cacheName);
            }
        }
    }


    public void refreshBankCache() {
        BankMasterResponse allBanks = bankQueryResolver.getAllBanks();
        allBanks.getBanks().forEach(bank -> {
            bankQueryResolver.getByBankId(bank.getId());
            bankQueryResolver.getByShortName(bank.getShortName());
        });
    }

    public void refreshStateCache() {
        commonQueryResolver.getAllStates();
    }

    public void refreshDistrictCache() {
        StateResponse allStates = commonQueryResolver.getAllStates();
        allStates.getStates().forEach(state -> {
            commonQueryResolver.getDistrictByStateId(state.getId());
        });
    }

    public void refreshCardVendorCache() {
        commonQueryResolver.getAllCardVendors();
    }

    public void refreshAccountTypeCache() {
        commonQueryResolver.getAllAccountTypes();
    }

    public void refreshCardTypeCache(){
        commonQueryResolver.getAllCardTypes();
    }
}