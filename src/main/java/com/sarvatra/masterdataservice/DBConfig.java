package com.sarvatra.masterdataservice;

import java.beans.PropertyVetoException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.mchange.v2.c3p0.ComboPooledDataSource;

@Configuration
public class DBConfig {

	@Value("${smui.db.url}")
	private String smuiDbUrl;

	@Value("${smui.db.username}")
	private String smuiUserName;

	@Value("${smui.db.password}")
	private String smuiPassword;

	@Value("${cms.db.url}")
	private String cmsDbUrl;

	@Value("${cms.db.username}")
	private String cmsUserName;

	@Value("${cms.db.password}")
	private String cmsPassword;

	@Value("${smui.jdbc.driverClassName}")
	private String driverClassName;

	@Value("${smui.jdbc.url}")
	private String url;

	@Value("${smui.jdbc.username}")
	private String username;

	@Value("${smui.jdbc.password}")
	private String password;

	@Value("${smui.minPoolSize}")
	private int minPoolSize;

	@Value("${smui.maxPoolSize}")
	private int maxPoolSize;

	@Value("${smui.initialPoolSize}")
	private int initialPoolSize;

	@Value("${smui.maxIdleTime}")
	private int maxIdleTime;

	@Value("${smui.idleConnectionTestPeriod}")
	private int idleConnectionTestPeriod;

	@Value("${smui.unreturnedConnectionTimeout}")
	private int unreturnedConnectionTimeout;

	@Value("${smui.debugUnreturnedConnectionStackTraces}")
	private boolean debugUnreturnedConnectionStackTraces;

	@Bean(name = "smuidb")
	public DataSource smuiDataSource() throws PropertyVetoException {
		ComboPooledDataSource ds = new ComboPooledDataSource();
		ds.setDriverClass(driverClassName);
		ds.setJdbcUrl(smuiDbUrl);
		ds.setUser(smuiUserName);
		ds.setPassword(smuiPassword);
		ds.setMinPoolSize(minPoolSize);
		ds.setMaxPoolSize(maxPoolSize);
		ds.setInitialPoolSize(initialPoolSize);
		ds.setMaxIdleTime(maxIdleTime);
		ds.setIdleConnectionTestPeriod(idleConnectionTestPeriod);
		ds.setUnreturnedConnectionTimeout(unreturnedConnectionTimeout);
		ds.setDebugUnreturnedConnectionStackTraces(debugUnreturnedConnectionStackTraces);
		return ds;
	}
/*
	@Bean(name = "cmsdb")
	public DataSource cmsDataSource() throws PropertyVetoException {
		ComboPooledDataSource ds = new ComboPooledDataSource();
		ds.setDriverClass(driverClassName);
		ds.setJdbcUrl(cmsDbUrl);
		ds.setUser(cmsUserName);
		ds.setPassword(cmsPassword);
		ds.setMinPoolSize(minPoolSize);
		ds.setMaxPoolSize(maxPoolSize);
		ds.setInitialPoolSize(initialPoolSize);
		ds.setMaxIdleTime(maxIdleTime);
		ds.setIdleConnectionTestPeriod(idleConnectionTestPeriod);
		ds.setUnreturnedConnectionTimeout(unreturnedConnectionTimeout);
		ds.setDebugUnreturnedConnectionStackTraces(debugUnreturnedConnectionStackTraces);
		return ds;
	}
*/
	public String getDecodedValue(String value) {
		String decodeValue;
		try {
			decodeValue = URLDecoder.decode(value, "UTF-8");
		} catch (UnsupportedEncodingException e) {
			// Handle exception accordingly
			e.printStackTrace();
			return null;
		}
		return decodeValue;
	}
}
