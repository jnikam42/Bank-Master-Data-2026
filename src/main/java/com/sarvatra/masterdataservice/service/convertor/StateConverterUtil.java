package com.sarvatra.masterdataservice.service.convertor;

import com.sarvatra.masterdataservice.db.model.SmtState;
import com.sarvatra.masterdataservice.model.State;

import java.util.List;

public class StateConverterUtil extends ConverterBase {
    public static void copyProperties(SmtState source, State state){
        state.setId(String.valueOf(source.getId()));
        state.setName(source.getStateName());
    }

    
    public static void copyStateFromDb(List<SmtState> source, List<State> target) {
        source.stream().map(smtState -> {
            State state = new State();
            copyProperties(smtState, state);
            return state;
        }).forEach(target::add);
    }
}
