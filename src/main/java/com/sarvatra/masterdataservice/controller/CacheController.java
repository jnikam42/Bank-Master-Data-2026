package com.sarvatra.masterdataservice.controller;

import com.sarvatra.masterdataservice.config.ConstantResponseMessages;
import com.sarvatra.masterdataservice.helper.Constants;
import com.sarvatra.masterdataservice.model.RestResponse;
import com.sarvatra.masterdataservice.service.CacheRefreshDB;
import com.sarvatra.masterdataservice.service.CacheRefreshFactory;
import org.hibernate.service.spi.ServiceException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
public class CacheController {

    @Autowired
    private CacheRefreshFactory factory;

    @PostMapping
    @RequestMapping("/refresh-cache")
    public RestResponse refreshCache(@RequestBody Map<String, String> body) {
        String cacheName = body.get(Constants.CACHE_NAME);
        if (cacheName == null) {
            return RestResponse.setResponse(Constants.INVALID_CACHE_NAME, ConstantResponseMessages.getResponseMessage(Constants.INVALID_CACHE_NAME));
        }
        CacheRefreshDB refresher = factory.getHandler(cacheName);
        if (refresher == null) {
            return RestResponse.setResponse(Constants.UNKNOWN_CACHE_NAME, ConstantResponseMessages.getResponseMessage(Constants.UNKNOWN_CACHE_NAME) + cacheName);
        }
        return refresher.refresh();

    }
}
