package org.logesh.dto;

import org.logesh.enums.ATMState;

public class UpdateATMStateRequestDto {

    private final String atmId;
    private final ATMState atmState;

    public UpdateATMStateRequestDto(String atmId, ATMState atmState) {
        this.atmId = atmId;
        this.atmState = atmState;
    }

    public String getAtmId() {
        return atmId;
    }

    public ATMState getAtmState() {
        return atmState;
    }

}
