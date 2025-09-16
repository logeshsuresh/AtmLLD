package org.logesh.apis;

import org.logesh.dto.CreateTransactionRequestDto;
import org.logesh.dto.CreateTransactionResponseDto;
import org.logesh.dto.UpdateATMStateRequestDto;
import org.logesh.dto.UpdateATMStateResponseDto;

public interface ATMBackendApi {
    CreateTransactionResponseDto createTransaction(CreateTransactionRequestDto createTransactionRequestDto);
    UpdateATMStateResponseDto updateATMState(UpdateATMStateRequestDto updateATMStateRequestDto);
}
