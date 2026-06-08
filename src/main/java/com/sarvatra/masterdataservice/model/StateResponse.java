package com.sarvatra.masterdataservice.model;

import java.util.List;

public class StateResponse extends RestResponse{

    public StateResponse(){
    }

    public StateResponse(List<State> states) {
        this.states = states;
    }

    private List<State> states;

    public List<State> getStates() {
        return states;
    }

    public void setStates(List<State> states) {
        this.states = states;
    }
}
