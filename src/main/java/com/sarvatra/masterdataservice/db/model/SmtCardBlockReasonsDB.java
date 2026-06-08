package com.sarvatra.masterdataservice.db.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = SmtCardBlockReasonsDB.TABLE_NAME)
public class SmtCardBlockReasonsDB {


    public static final String TABLE_NAME = "SMT_CARD_BLOCK_REASONS";

    @Id
    @Column(name = "CODE")
    private Long code;

    @Column(name = "DESCRIPTION")
    private String description;

    @Column(name = "BANK_CHARGE")
    private Long bankCharge;

    @Column(name = "SERVICE_PROVIDER_CHARGE")
    private Long serviceProviderCharge;

    @Column(name = "ALLOW_REISSUE")
    private String allowReissue;

    @Column(name = "CHECK_TXNS")
    private String checkTxns;

    @Column(name = "APPLICATION_REQ")
    private String applicationReq;

    @Column(name = "SP_CHARGE_WAIVE_ALLOW")
    private String spChargeWaiveAllow;

    @Column(name = "IS_DISPLAY")
    private String isDisplay;

    @Column(name = "SMS_DETAILS")
    private String smsDetails;

    public Long getCode() {
        return code;
    }

    public void setCode(Long code) {
        this.code = code;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Long getBankCharge() {
        return bankCharge;
    }

    public void setBankCharge(Long bankCharge) {
        this.bankCharge = bankCharge;
    }

    public Long getServiceProviderCharge() {
        return serviceProviderCharge;
    }

    public void setServiceProviderCharge(Long serviceProviderCharge) {
        this.serviceProviderCharge = serviceProviderCharge;
    }

    public String getAllowReissue() {
        return allowReissue;
    }

    public void setAllowReissue(String allowReissue) {
        this.allowReissue = allowReissue;
    }

    public String getCheckTxns() {
        return checkTxns;
    }

    public void setCheckTxns(String checkTxns) {
        this.checkTxns = checkTxns;
    }

    public String getApplicationReq() {
        return applicationReq;
    }

    public void setApplicationReq(String applicationReq) {
        this.applicationReq = applicationReq;
    }

    public String getSpChargeWaiveAllow() {
        return spChargeWaiveAllow;
    }

    public void setSpChargeWaiveAllow(String spChargeWaiveAllow) {
        this.spChargeWaiveAllow = spChargeWaiveAllow;
    }

    public String getIsDisplay() {
        return isDisplay;
    }

    public void setIsDisplay(String isDisplay) {
        this.isDisplay = isDisplay;
    }

    public String getSmsDetails() {
        return smsDetails;
    }

    public void setSmsDetails(String smsDetails) {
        this.smsDetails = smsDetails;
    }
}