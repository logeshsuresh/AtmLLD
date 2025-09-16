package org.logesh.models;

import org.logesh.enums.CardType;

public class VisaDebitCard extends Card implements Debit, Visa {

    public VisaDebitCard(long cardNumber, int pin, String name, String bankName) {
        super(cardNumber, pin, name, CardType.DEBIT_CARD, bankName);
    }

    @Override
    public void makePinPayment() {
        this.connectToVisa();
        System.out.println("Making payment via Visa Debit Card...");
    }

    @Override
    public void connectToVisa() {
        System.out.println("Connecting to Visa network...");
    }

}
