package org.logesh.factories;

import org.logesh.enums.CardType;
import org.logesh.services.CardService;
import org.logesh.services.impl.CreditCardService;
import org.logesh.services.impl.DebitCardService;

public class CardServiceFactory {

    public static CardService getCardService(CardType cardType) {
        CardService cardService = null;
        if (cardType == CardType.CREDIT_CARD) {
            cardService = new CreditCardService();
        } else if (cardType == CardType.DEBIT_CARD) {
            cardService = new DebitCardService();
        }
        return cardService;
    }

}
