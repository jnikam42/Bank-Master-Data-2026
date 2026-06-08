package com.sarvatra.masterdataservice.config;

import java.util.Map;

import jakarta.annotation.PostConstruct;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "db.mappings")
public class DbMappingsConfig {

	private Map<String, String> tables;
	private Map<String, String> columns;

	private static Map<String, String> staticTables;
	private static Map<String, String> staticColumns;

	public void setTables(Map<String, String> tables) {
		this.tables = tables;
	}

	public void setColumns(Map<String, String> columns) {
		this.columns = columns;
	}

	public Map<String, String> getTables() {
		return tables;
	}

	public Map<String, String> getColumns() {
		return columns;
	}

	@PostConstruct
	public void initStaticMaps() {
		staticTables = this.tables;
		staticColumns = this.columns;
	}

	public static String resolveTable(String db, String tableAlias) {
		if (staticTables == null)
			throw new IllegalStateException("Tables not initialized yet");
		return staticTables.get(db + "." + tableAlias);
	}

	public static String resolveColumn(String db, String tableAlias, String columnAlias) {
		if (staticColumns == null)
			throw new IllegalStateException("Columns not initialized yet");
		return staticColumns.get(db + "." + tableAlias + "." + columnAlias);
	}
}
