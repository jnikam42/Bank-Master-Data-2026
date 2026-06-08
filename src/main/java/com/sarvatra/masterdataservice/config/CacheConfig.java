package com.sarvatra.masterdataservice.config;

import com.sarvatra.masterdataservice.helper.Constants;
import org.springframework.boot.autoconfigure.cache.JCacheManagerCustomizer;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.cache.CacheManager;
import javax.cache.configuration.MutableConfiguration;

@Configuration
@EnableCaching
public class CacheConfig {

    @Bean
    public JCacheManagerCustomizer cacheManagerCustomizer() {
        return new JCacheManagerCustomizer() {
            @Override
            public void customize(CacheManager cacheManager) {
                MutableConfiguration<Object, Object> config = new MutableConfiguration<>()
                        .setStoreByValue(false)
                        .setStatisticsEnabled(true);

                cacheManager.createCache(Constants.CARD_VENDOR_CACHE_NAME, config);
                cacheManager.createCache(Constants.ACCOUNT_CACHE_NAME, config);
                cacheManager.createCache(Constants.STATES_CACHE_NAME, config);
                cacheManager.createCache(Constants.DISTRICT_CACHE_NAME, config);
                cacheManager.createCache(Constants.BANK_DETAILS_CACHE_NAME,config);
                cacheManager.createCache(Constants.BANK_ID_CACHE_NAME,config);
                cacheManager.createCache(Constants.BANK_SHORT_CODE_CACHE_NAME,config);
                cacheManager.createCache(Constants.CARD_TYPE_CACHE_NAME, config);
            }
        };
    }
}