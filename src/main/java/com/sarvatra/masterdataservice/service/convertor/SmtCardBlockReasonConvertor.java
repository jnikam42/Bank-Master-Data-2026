package com.sarvatra.masterdataservice.service.convertor;

import com.sarvatra.masterdataservice.db.model.SmtCardBlockReasonsDB;
import com.sarvatra.masterdataservice.dto.SmtCardBlockReasonsDTO;
import com.sarvatra.masterdataservice.dto.SmtCardBlockReasonsResponse;
import java.util.ArrayList;
import java.util.List;

public final class SmtCardBlockReasonConvertor extends ConverterBase{

    public static void toDto(SmtCardBlockReasonsResponse target, List<SmtCardBlockReasonsDB> source) {
        List<SmtCardBlockReasonsDTO> res = new ArrayList<>();
        for (SmtCardBlockReasonsDB db : source){
            SmtCardBlockReasonsDTO dto = new SmtCardBlockReasonsDTO();
            convert(db, dto);
            res.add(dto);
        }
        target.setCardBlockReasons(res);

    }
}
