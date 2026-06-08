package com.sarvatra.masterdataservice.model;

import com.sarvatra.masterdataservice.db.model.SmtCardTypeMaster;

import java.util.List;

public class CardTypeResponse extends RestResponse{

    private List<SmtCardTypeMaster> cardTypes;

    public CardTypeResponse() {
    }
    public CardTypeResponse(List<SmtCardTypeMaster> cardTypes) {
        super();
        this.cardTypes=cardTypes;
    }

    public List<SmtCardTypeMaster> getCardTypes() {
        return cardTypes;
    }

    public void setCardTypes(List<SmtCardTypeMaster> cardTypes) {
        this.cardTypes = cardTypes;
    }
}
