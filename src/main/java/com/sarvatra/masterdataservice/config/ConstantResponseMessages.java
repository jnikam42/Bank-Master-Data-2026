package com.sarvatra.masterdataservice.config;

import org.springframework.context.EnvironmentAware;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.core.env.Environment;

@Configuration
@PropertySource("classpath:messages.properties")
public class ConstantResponseMessages  implements EnvironmentAware {
	
    private static Environment environment;
    
	public void setEnvironment(Environment environment) {
        ConstantResponseMessages.environment = environment;
    }
	
	public static String getResponseMessage(String responseCode) {
		return environment.getProperty(responseCode);
	}

}