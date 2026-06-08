package com.sarvatra.masterdataservice;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import com.sarvatra.masterdataservice.helper.Constants;

@Component
public class DataSourceConfig {

	private final DataSource smuidb;

	public DataSourceConfig(@Qualifier("smuidb") DataSource smuidb) {
		this.smuidb = smuidb;
	}

	public JdbcTemplate getJdbcTemplate(String dbConfig) {
		switch (dbConfig) {
		case Constants.SMUI:
		case "smuidb":
			return new JdbcTemplate(smuidb);
		default:
			throw new IllegalArgumentException("Unknown DB config: " + dbConfig);
		}
	}
}
