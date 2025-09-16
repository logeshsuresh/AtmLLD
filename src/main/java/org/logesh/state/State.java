package org.logesh.state;

import org.logesh.enums.ATMState;
import org.logesh.models.Card;

public interface State {
    int initTransaction();
    boolean readCardDetailsAndPin(Card card, int pin);
    int dispenseCash(int transactionId, Card card, double amount);
    void ejectCard();
    boolean readCashWithdrawalDetails(int transactionId, Card card, double amount);
    boolean cancelTransaction(int transactionId);
    ATMState getState();
}
