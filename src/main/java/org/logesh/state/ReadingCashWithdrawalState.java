package org.logesh.state;

import org.logesh.enums.ATMState;
import org.logesh.factories.CardServiceFactory;
import org.logesh.models.ATM;
import org.logesh.models.Card;

public class ReadingCashWithdrawalState implements State {

    private final ATM atm;

    public ReadingCashWithdrawalState(ATM atm) {
        this.atm = atm;
    }

    @Override
    public int initTransaction() {
        throw new IllegalStateException("Cannot initialize transaction in reading cash withdrawal state");
    }

    @Override
    public boolean readCardDetailsAndPin(Card card, int pin) {
       throw new IllegalStateException("Card details and pin already read");
    }

    @Override
    public int dispenseCash(int transactionId, Card card, double amount) {
        throw new IllegalStateException("Cannot dispense cash");
    }

    @Override
    public void ejectCard() {
        throw new IllegalStateException("Cannot eject card");
    }

    @Override
    public boolean readCashWithdrawalDetails(int transactionId, Card card, double amount) {
        boolean canWithdraw = CardServiceFactory.getCardService(card.getCardType()).validateWithdrawal(transactionId, amount);
        if (canWithdraw) {
            this.atm.updateATMState(new DispensingCashState(atm));
        } else {
            this.atm.updateATMState(new ReadingCashWithdrawalState(atm));
        }
        return canWithdraw;
    }

    @Override
    public boolean cancelTransaction(int transactionId) {
        this.atm.updateATMState(new ReadyForTransactionState(atm));
        return true;
    }

    @Override
    public ATMState getState() {
        return ATMState.READING_CASH_WITHDRAWAL_DETAILS;
    }

}
