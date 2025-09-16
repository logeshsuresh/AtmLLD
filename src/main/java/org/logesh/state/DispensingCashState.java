package org.logesh.state;

import org.logesh.enums.ATMState;
import org.logesh.factories.CardServiceFactory;
import org.logesh.models.ATM;
import org.logesh.models.Card;

public class DispensingCashState implements State {

    private final ATM atm;

    public DispensingCashState(ATM atm) {
        this.atm = atm;
    }

    @Override
    public int initTransaction() {
        throw new IllegalStateException("Cannot initialize transaction in dispensing cash state");
    }

    @Override
    public boolean readCardDetailsAndPin(Card card, int pin) {
        throw new IllegalStateException("Cannot read card details and pin in dispensing cash state");
    }

    @Override
    public int dispenseCash(int transactionId, Card card, double amount) {
        boolean isDispenseSuccess = CardServiceFactory.getCardService(card.getCardType()).doTransaction(transactionId, card, amount);
        if (isDispenseSuccess) {
            this.atm.updateATMState(new EjectingCardState(atm));
            return (int) amount;
        } else {
            this.atm.updateATMState(new ReadingCashWithdrawalState(atm));
            return 0;
        }
    }

    @Override
    public void ejectCard() {
        throw new IllegalStateException("Cannot eject card");
    }

    @Override
    public boolean readCashWithdrawalDetails(int transactionId, Card card, double amount) {
        throw new IllegalStateException("Cannot read cash withdrawal details in dispensing cash state");
    }

    @Override
    public boolean cancelTransaction(int transactionId) {
        throw new IllegalStateException("Cannot cancel transaction while dispensing cash");
    }

    @Override
    public ATMState getState() {
        return ATMState.DISPENSING_CASH;
    }

}
