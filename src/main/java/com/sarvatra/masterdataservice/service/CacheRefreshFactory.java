package com.sarvatra.masterdataservice.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class CacheRefreshFactory {

    @Autowired
    private Map<String, CacheRefreshDB> cacheHandlers;

    public CacheRefreshDB getHandler(String cacheName) {
        return cacheHandlers.get(cacheName);
    }
}
