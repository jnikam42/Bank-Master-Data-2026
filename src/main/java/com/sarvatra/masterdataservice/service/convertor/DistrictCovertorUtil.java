package com.sarvatra.masterdataservice.service.convertor;

import com.sarvatra.masterdataservice.db.model.SmtDistrict;
import com.sarvatra.masterdataservice.model.District;

import java.util.List;

public class DistrictCovertorUtil extends ConverterBase {
    public static void copyProperties(SmtDistrict source, District target) {
        target.setId(String.valueOf(source.getId()));
        target.setDistrictName(source.getDistrictName());
//        target.setStateId(String.valueOf(source.getState()));
    }

    
    public static void copyStateFromDb(List<SmtDistrict> source, List<District> target) {
        source.stream().map(smtDistrict -> {
            District district = new District();
            copyProperties(smtDistrict, district);
            return district;
        }).forEach(target::add);
    }
}
