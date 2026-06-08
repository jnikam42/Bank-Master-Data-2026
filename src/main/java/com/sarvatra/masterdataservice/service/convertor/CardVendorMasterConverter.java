package com.sarvatra.masterdataservice.service.convertor;

import com.sarvatra.masterdataservice.db.model.SmtCardVendorMaster;
import com.sarvatra.masterdataservice.model.CardVendorMaster;

import java.util.List;

public class CardVendorMasterConverter extends ConverterBase {
    public static void copyProperties(SmtCardVendorMaster source, CardVendorMaster target){
        target.setVnid(String.valueOf(source.getVnid()));
        target.setVendorName(source.getVendorName());
        target.setFormatType(String.valueOf(source.getFormatType()));
    }

    
    public static void copyStateFromDb(List<SmtCardVendorMaster> source, List<CardVendorMaster> target) {
        source.stream().map(cardVendorMasterDb -> {
            CardVendorMaster cardVendorMaster = new CardVendorMaster();
            copyProperties(cardVendorMasterDb, cardVendorMaster);
            return cardVendorMaster;
        }).forEach(target::add);
    }
}
