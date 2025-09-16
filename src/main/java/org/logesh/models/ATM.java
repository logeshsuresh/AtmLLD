package org.logesh.models;

import org.logesh.apis.ATMBackendApi;
import org.logesh.dto.CreateTransactionRequestDto;
import org.logesh.dto.UpdateATMStateRequestDto;
import org.logesh.state.ReadyForTransactionState;
import org.logesh.state.State;

public class ATM {

    private final String atmId;
    private final ATMBackendApi atmBackendApi;
    private State state;

    public ATM(String atmId, ATMBackendApi atmBackendApi) {
        this.atmId = atmId;
        this.atmBackendApi = atmBackendApi;
        this.state = new ReadyForTransactionState(this);
    }

    public String getAtmId() {
        return atmId;
    }

    public State getState() {
        return state;
    }

    public void setState(State state) {
        this.state = state;
    }

    public int createTransaction() {
        return this.atmBackendApi.createTransaction(new CreateTransactionRequestDto(this.atmId)).getTransactionId();
    }

    public void updateATMState(State newState) {
        setState(newState);
        this.atmBackendApi.updateATMState(new UpdateATMStateRequestDto(this.atmId, newState.getState()));
    }

}
