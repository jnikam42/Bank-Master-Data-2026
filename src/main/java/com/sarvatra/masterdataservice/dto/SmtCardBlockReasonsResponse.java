package com.sarvatra.masterdataservice.dto;

import com.sarvatra.masterdataservice.model.RestResponse;

import java.util.List;


public class SmtCardBlockReasonsResponse extends RestResponse {

    List<SmtCardBlockReasonsDTO> cardBlockReasons;

    public List<SmtCardBlockReasonsDTO> getCardBlockReasons() {
        return cardBlockReasons;
    }

    public void setCardBlockReasons(List<SmtCardBlockReasonsDTO> cardBlockReasons) {
        this.cardBlockReasons = cardBlockReasons;
    }
}