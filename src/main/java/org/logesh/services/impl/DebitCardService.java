package org.logesh.services.impl;

import org.logesh.models.Card;
import org.logesh.services.CardService;

public class DebitCardService implements CardService {

    @Override
    public boolean validateCard(Card card, int pin) {
        return card.getPin() == pin;
    }

    @Override
    public boolean validateWithdrawal(int transactionId,  double amount) {
        // api to fetch the amount available in the account
        return true;
    }

    @Override
    public boolean doTransaction(int transactionId, Card card, double amount) {
        // api to deduct money from the account
        return true;
    }

}
