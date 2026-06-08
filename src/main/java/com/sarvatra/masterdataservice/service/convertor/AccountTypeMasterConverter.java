package com.sarvatra.masterdataservice.service.convertor;

import com.sarvatra.masterdataservice.db.model.SmtAccountTypeMaster;
import com.sarvatra.masterdataservice.db.model.SmtCardVendorMaster;
import com.sarvatra.masterdataservice.model.AccountTypeMaster;
import com.sarvatra.masterdataservice.model.CardVendorMaster;

import java.util.List;

public class AccountTypeMasterConverter extends ConverterBase {
    public static void copyProperties(SmtAccountTypeMaster source, AccountTypeMaster target){
        ConverterBase.copyProperties(source,target);
    }

    
    public static void copyStateFromDb(List<SmtAccountTypeMaster> source, List<AccountTypeMaster> target) {
        source.stream().map(accountTypeMasterDb -> {
            AccountTypeMaster accountTypeMaster = new AccountTypeMaster();
            copyProperties(accountTypeMasterDb, accountTypeMaster);
            return accountTypeMaster;
        }).forEach(target::add);
    }
}
