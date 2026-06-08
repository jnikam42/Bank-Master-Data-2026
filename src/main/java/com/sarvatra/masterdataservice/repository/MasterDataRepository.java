package com.sarvatra.masterdataservice.repository;

import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.Collections;
import java.util.List;
import java.util.Map;

@Repository
public class MasterDataRepository {

    public Map<String, Object> getMasterData(JdbcTemplate jdbcTemplate, String tableName, String primaryKeyColumn, Long id) {
        String sql = "SELECT * FROM " + tableName + " WHERE " + primaryKeyColumn + " = ?";
        try {
            return jdbcTemplate.queryForMap(sql, id);
        } catch (EmptyResultDataAccessException e) {
            return Collections.emptyMap();
        }
    }

    public Map<String, Object> getMasterData(JdbcTemplate jdbcTemplate, String tableName, String columnName, String columnValue) {
        String sql = "SELECT * FROM " + tableName + " WHERE " + columnName + " = ?";
        try {
            return jdbcTemplate.queryForMap(sql, columnValue);
        } catch (EmptyResultDataAccessException e) {
            return Collections.emptyMap();
        }
    }

    public <T> List<T> fetchCardBlockReasons(JdbcTemplate jdbcTemplate, String tableName, Class<T> clazz) {
        String sql = "SELECT * FROM " + tableName;
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(clazz));
    }

}
