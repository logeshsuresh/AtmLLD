package org.logesh.services.impl;

import org.logesh.models.Card;
import org.logesh.services.CardService;

public class CreditCardService implements CardService {

    @Override
    public boolean validateCard(Card card, int pin) {
        return card.getPin() == pin;
    }

    @Override
    public boolean validateWithdrawal(int transactionId, double amount) {
        return true;
    }

    @Override
    public boolean doTransaction(int transactionId, Card card, double amount) {
        return true;
    }

}
