package com.sarvatra.masterdataservice.service;

import com.sarvatra.masterdataservice.model.RestResponse;
import org.hibernate.service.spi.ServiceException;

public interface CacheRefreshDB {
    RestResponse refresh() throws ServiceException;
}
