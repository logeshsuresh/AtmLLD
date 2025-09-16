package org.logesh.state;

import org.logesh.enums.ATMState;
import org.logesh.models.ATM;
import org.logesh.models.Card;

public class ReadyForTransactionState implements State {

    private final ATM atm;

    public ReadyForTransactionState(ATM atm) {
        this.atm = atm;
    }

    @Override
    public int initTransaction() {
        int transactionId = this.atm.createTransaction();
        this.atm.updateATMState(new ReadCardDetailsAndPinState(atm));
        return transactionId;
    }

    @Override
    public boolean readCardDetailsAndPin(Card card, int pin) {
        throw new IllegalStateException("Cannot read card details without inserting card");
    }

    @Override
    public int dispenseCash(int transactionId, Card card, double amount) {
        throw new IllegalStateException("Cannot dispense cash without reading card details or pin");
    }

    @Override
    public void ejectCard() {
        throw new IllegalStateException("Cannot eject card without reading card details or pin");
    }

    @Override
    public boolean readCashWithdrawalDetails(int transactionId, Card card, double amount) {
        throw new IllegalStateException("Cannot read cash withdrawal details without reading card details and pin");
    }

    @Override
    public boolean cancelTransaction(int transactionId) {
        throw new IllegalStateException("Cannot cancel transaction in ready state");
    }

    @Override
    public ATMState getState() {
        return ATMState.READY_FOR_TRANSACTION;
    }

}
