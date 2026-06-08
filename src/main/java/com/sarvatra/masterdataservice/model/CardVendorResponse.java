package com.sarvatra.masterdataservice.model;

import java.util.List;

public class CardVendorResponse extends RestResponse{

    private List<CardVendorMaster> cardVendors;

    public CardVendorResponse(List<CardVendorMaster> cardVendors) {
        super();
        this.cardVendors=cardVendors;
    }
    public CardVendorResponse() {
    super();
    }

    public List<CardVendorMaster> getCardVendors() {
        return cardVendors;
    }

    public void setCardVendors(List<CardVendorMaster> cardVendors) {
        this.cardVendors = cardVendors;
    }
}
