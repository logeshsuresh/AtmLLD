package org.logesh.state;

import org.logesh.enums.ATMState;
import org.logesh.factories.CardServiceFactory;
import org.logesh.models.ATM;
import org.logesh.models.Card;
import org.logesh.services.CardService;

public class ReadCardDetailsAndPinState implements State {

    private final ATM atm;

    public ReadCardDetailsAndPinState(ATM atm) {
        this.atm = atm;
    }

    @Override
    public int initTransaction() {
        throw new IllegalStateException("Transaction already initiated, cannot initiate new transaction while reading card details and pin");
    }

    @Override
    public boolean readCardDetailsAndPin(Card card, int pin) {
        CardService cardService = CardServiceFactory.getCardService(card.getCardType());
        boolean isCardValid = cardService.validateCard(card, pin);
        if (isCardValid) {
            this.atm.updateATMState(new ReadingCashWithdrawalState(atm));
        } else {
            this.atm.updateATMState(new ReadyForTransactionState(atm));
        }
        return isCardValid;
    }

    @Override
    public int dispenseCash(int transactionId, Card card, double amount) {
        throw new IllegalStateException("Cannot dispense cash while reading card details and pin");
    }

    @Override
    public void ejectCard() {
        throw new IllegalStateException("Cannot eject card while reading card details and pin");
    }

    @Override
    public boolean readCashWithdrawalDetails(int transactionId, Card card, double amount) {
        throw new IllegalStateException("Cannot read cash withdrawal details while reading card details and pin");
    }

    @Override
    public boolean cancelTransaction(int transactionId) {
        this.atm.updateATMState(new ReadyForTransactionState(atm));
        return true;
    }

    @Override
    public ATMState getState() {
        return ATMState.READ_CARD_DETAILS_AND_PIN;
    }

}
