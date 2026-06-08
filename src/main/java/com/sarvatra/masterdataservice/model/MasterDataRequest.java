package com.sarvatra.masterdataservice.model;

public class MasterDataRequest {
    private String dbConfig;
    private String tableName;
    private Long id;

    // Getters and setters
    public String getDbConfig() {
        return dbConfig;
    }

    public void setDbConfig(String dbConfig) {
        this.dbConfig = dbConfig;
    }

    public String getTableName() {
        return tableName;
    }

    public void setTableName(String tableName) {
        this.tableName = tableName;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
