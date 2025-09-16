package org.logesh.services;

import org.logesh.models.Card;

public interface CardService {
    boolean validateCard(Card card, int pin);
    boolean validateWithdrawal(int transactionId,  double amount);
    boolean doTransaction(int transactionId, Card card, double amount);
}
