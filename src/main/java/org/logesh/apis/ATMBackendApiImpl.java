package org.logesh.apis;

import org.logesh.dto.CreateTransactionRequestDto;
import org.logesh.dto.CreateTransactionResponseDto;
import org.logesh.dto.UpdateATMStateRequestDto;
import org.logesh.dto.UpdateATMStateResponseDto;

import java.util.concurrent.ThreadLocalRandom;

public class ATMBackendApiImpl implements ATMBackendApi {

    @Override
    public CreateTransactionResponseDto createTransaction(CreateTransactionRequestDto createTransactionRequestDto) {
        if (createTransactionRequestDto.getAtmId().isEmpty()) {
            throw new IllegalArgumentException(String.format("ATM id : {} cannot be empty", createTransactionRequestDto.getAtmId()));
        }
        CreateTransactionResponseDto createTransactionResponseDto = new CreateTransactionResponseDto(ThreadLocalRandom.current().nextInt(0, 100000) * createTransactionRequestDto.getAtmId().length());
        if (createTransactionResponseDto.getTransactionId() == 0) {
            throw new IllegalArgumentException("Transaction id cannot be 0");
        }
        return createTransactionResponseDto;
    }

    @Override
    public UpdateATMStateResponseDto updateATMState(UpdateATMStateRequestDto updateATMStateRequestDto) {
        return new UpdateATMStateResponseDto(true);
    }

}
