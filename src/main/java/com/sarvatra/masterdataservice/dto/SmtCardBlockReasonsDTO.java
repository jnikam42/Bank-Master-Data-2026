package com.sarvatra.masterdataservice.dto;


public class SmtCardBlockReasonsDTO {

    private Long code;
    private Long bankCharge;
    private String allowReissue;

    public Long getCode() {
        return code;
    }

    public void setCode(Long code) {
        this.code = code;
    }

    public Long getBankCharge() {
        return bankCharge;
    }

    public void setBankCharge(Long bankCharge) {
        this.bankCharge = bankCharge;
    }

    public String getAllowReissue() {
        return allowReissue;
    }

    public void setAllowReissue(String allowReissue) {
        this.allowReissue = allowReissue;
    }
}