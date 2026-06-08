package com.sarvatra.masterdataservice.service;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.sarvatra.masterdataservice.db.model.SmtCardBlockReasonsDB;
import com.sarvatra.masterdataservice.dto.SmtCardBlockReasonsResponse;
import com.sarvatra.masterdataservice.service.convertor.SmtCardBlockReasonConvertor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import com.sarvatra.masterdataservice.DataSourceConfig;
import com.sarvatra.masterdataservice.config.DbMappingsConfig;
import com.sarvatra.masterdataservice.helper.Constants;
import com.sarvatra.masterdataservice.model.RestResponse;
import com.sarvatra.masterdataservice.model.ValueExistsResponse;
import com.sarvatra.masterdataservice.repository.MasterDataRepository;

@Service
public class MasterDataService {

	@Autowired
	private DataSourceConfig dataSourceConfig;

	@Autowired
	private MasterDataRepository masterDataRepository;

	@Autowired
	private Environment environment;

	public Map<String, Object> getMasterData(String dbConfig, String tableName, Long id) {
		JdbcTemplate jdbcTemplate = dataSourceConfig.getJdbcTemplate(dbConfig);
		String primaryKeyColumn = getPrimaryKeyColumn(tableName);
		Map<String, Object> result = masterDataRepository.getMasterData(jdbcTemplate, tableName, primaryKeyColumn, id);
		return mapToJsonFields(result);
	}

	public Map<String, Object> findByColumnName(String dbConfig, String tableName, String columnName, String findByValue) {
		JdbcTemplate jdbcTemplate = dataSourceConfig.getJdbcTemplate(dbConfig);
		Map<String, Object> result = masterDataRepository.getMasterData(jdbcTemplate, tableName, columnName, findByValue);
		return mapToJsonFields(result);
	}

	private String getPrimaryKeyColumn(String tableName) {
		String key = tableName + "-id";
		return environment.getProperty(key, "id"); // Default to "id" if not specified
	}

	private Map<String, Object> mapToJsonFields(Map<String, Object> result) {
		Map<String, Object> formattedResult = new HashMap<>();
		for (Map.Entry<String, Object> entry : result.entrySet()) {
			String key = entry.getKey();
			Object value = entry.getValue();

			// Format date and timestamp values
			if (value instanceof Date) {
				value = formatDate((Date) value);
			}

			formattedResult.put(key, value);
		}
		return formattedResult;
	}

	private String formatDate(Date date) {
		SimpleDateFormat dateFormat;
		if (hasTimeComponent(date)) {
			dateFormat = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
		} else {
			dateFormat = new SimpleDateFormat("dd-MM-yyyy");
		}
		return dateFormat.format(date);
	}

	private boolean hasTimeComponent(Date date) {
		SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm:ss");
		return !timeFormat.format(date).equals("000000");
	}

	public RestResponse checkByColumnName(String dbConfig, String tableName, String columnName, String columnValue) {
		JdbcTemplate jdbcTemplate = dataSourceConfig.getJdbcTemplate(dbConfig);
		String realTable = DbMappingsConfig.resolveTable(Constants.SMUI, tableName);
		String realColumn = DbMappingsConfig.resolveColumn(Constants.SMUI, tableName, columnName);
		Map<String, Object> result = masterDataRepository.getMasterData(jdbcTemplate, realTable, realColumn,
				columnValue);
		ValueExistsResponse response = new ValueExistsResponse();
		if (result == null || result.isEmpty()) {
			response.setExists(false);
		} else {
			response.setExists(true);
		}
		return response;
	}

	public RestResponse fetchCardBlockReasons() {
		JdbcTemplate jdbcTemplate = dataSourceConfig.getJdbcTemplate(Constants.SMUI_DB);
		List<SmtCardBlockReasonsDB> source = masterDataRepository.fetchCardBlockReasons(jdbcTemplate, Constants.TABLE_NAME_SMT_CARD_BLOCK_REASONS, SmtCardBlockReasonsDB.class);
		SmtCardBlockReasonsResponse target = new SmtCardBlockReasonsResponse();
		SmtCardBlockReasonConvertor.toDto(target, source);
		return target;
	}
	
}
