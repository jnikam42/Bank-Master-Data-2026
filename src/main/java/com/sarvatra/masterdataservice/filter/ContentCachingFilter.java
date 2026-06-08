package com.sarvatra.masterdataservice.filter;

import com.sarvatra.masterdataservice.helper.LogAdaptor;
import com.sarvatra.masterdataservice.helper.LoggerUtil;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.util.ContentCachingResponseWrapper;

import java.io.IOException;

@Order(value = Ordered.HIGHEST_PRECEDENCE)
@Component
@WebFilter(filterName = "ContentCachingFilter")
public class ContentCachingFilter extends OncePerRequestFilter {
	
	private static final LogAdaptor LOG = LoggerUtil.getLogger("ContentCachingFilter");

    @Override
    protected void doFilterInternal(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse, FilterChain filterChain) throws ServletException, IOException {
    	CachedBodyHttpServletRequest requestWrapper = new CachedBodyHttpServletRequest(httpServletRequest);
		ContentCachingResponseWrapper responseWrapper = new ContentCachingResponseWrapper(httpServletResponse);
		
		LOG.info("Request Body: " + new String(requestWrapper.getCachedBody()));
		
		long startTime = System.currentTimeMillis();
		filterChain.doFilter(requestWrapper, responseWrapper);
		long timeTaken = System.currentTimeMillis() - startTime;

		String contentType = responseWrapper.getContentType();
		String responseBody = getStringValue(responseWrapper.getContentAsByteArray());
		LOG.info("Response body: " + responseBody);
		LOG.info("Time taken :" + timeTaken + "ms");
		responseWrapper.copyBodyToResponse();
        
    }
    
    @Override
	protected boolean shouldNotFilter(HttpServletRequest request) throws ServletException {
	    String contentType = request.getContentType();
	    return !request.getMethod().equalsIgnoreCase("POST") || (contentType != null && !contentType.contains("application/json"));
	}
    
    private String getStringValue(byte[] contentAsByteArray) {
		return new String(contentAsByteArray, 0, contentAsByteArray.length);
	}
    
}