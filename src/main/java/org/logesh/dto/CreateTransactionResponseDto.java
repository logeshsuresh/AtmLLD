package org.logesh.dto;

public class CreateTransactionResponseDto {

    private final int transactionId;

    public CreateTransactionResponseDto(int transactionId) {
        this.transactionId = transactionId;
    }

    public int getTransactionId() {
        return transactionId;
    }

}
