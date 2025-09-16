package org.logesh.state;

import org.logesh.enums.ATMState;
import org.logesh.models.ATM;
import org.logesh.models.Card;

public class EjectingCardState implements State {

    private final ATM atm;

    public EjectingCardState(ATM atm) {
        this.atm = atm;
    }

    @Override
    public int initTransaction() {
        throw new IllegalStateException("Cannot initialize transaction while ejecting card");
    }

    @Override
    public boolean readCardDetailsAndPin(Card card, int pin) {
        throw new IllegalStateException("Cannot read card details and pin while ejecting card");
    }

    @Override
    public int dispenseCash(int transactionId, Card card, double amount) {
        throw new IllegalStateException("Cannot dispense cash while ejecting card");
    }

    @Override
    public void ejectCard() {
        this.atm.updateATMState(new ReadyForTransactionState(atm));
    }

    @Override
    public boolean readCashWithdrawalDetails(int transactionId, Card card, double amount) {
        throw new IllegalStateException("Cannot read cash withdrawal details while ejecting card");
    }

    @Override
    public boolean cancelTransaction(int transactionId) {
        throw new IllegalStateException("Cannot cancel transaction while ejecting card");
    }

    @Override
    public ATMState getState() {
        return ATMState.EJECTING_CARD;
    }

}
