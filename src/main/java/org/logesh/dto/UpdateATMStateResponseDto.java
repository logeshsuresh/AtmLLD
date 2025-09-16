package org.logesh.dto;

public class UpdateATMStateResponseDto {

    private final boolean isAtmStateUpdated;

    public UpdateATMStateResponseDto(boolean isAtmStateUpdated) {
        this.isAtmStateUpdated = isAtmStateUpdated;
    }

    public boolean isAtmStateUpdated() {
        return isAtmStateUpdated;
    }

}
