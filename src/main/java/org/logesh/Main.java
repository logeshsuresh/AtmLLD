package org.logesh;

import org.logesh.apis.ATMBackendApi;
import org.logesh.apis.ATMBackendApiImpl;
import org.logesh.models.ATM;
import org.logesh.models.Card;
import org.logesh.models.VisaDebitCard;

public class Main {
    public static void main(String[] args) {

        // 1️⃣ Setup ATM with backend API
        ATMBackendApi atmBackendApi = new ATMBackendApiImpl();
        ATM atm = new ATM("ATM-123", atmBackendApi);

        // 2️⃣ Create a card for simulation
        Card card = new VisaDebitCard(1234567890123456L, 1234, "John Doe", "HDFC");

        try {
            System.out.println("💳 ATM is ready. Starting transaction...");

            // 3️⃣ Initialize a transaction
            int transactionId = atm.getState().initTransaction();
            System.out.println("✅ Transaction created with ID: " + transactionId);

            // 4️⃣ Read card + pin
            boolean isCardValid = atm.getState().readCardDetailsAndPin(card, 1234);
            if (!isCardValid) {
                System.out.println("❌ Invalid card or PIN. Ending transaction.");
                return;
            }
            System.out.println("✅ Card validated successfully.");

            // 5️⃣ Read withdrawal details
            boolean canWithdraw = atm.getState().readCashWithdrawalDetails(transactionId, card, 500);
            if (!canWithdraw) {
                System.out.println("❌ Insufficient balance or withdrawal not allowed.");
                atm.getState().cancelTransaction(transactionId);
                return;
            }
            System.out.println("✅ Withdrawal approved. Dispensing cash...");

            // 6️⃣ Dispense cash
            int cashDispensed = atm.getState().dispenseCash(transactionId, card, 500);
            System.out.println("💵 Dispensed: " + cashDispensed);

            // 7️⃣ Eject card
            atm.getState().ejectCard();
            System.out.println("✅ Card ejected. Transaction complete.");

        } catch (Exception e) {
            System.out.println("⚠️ Error during transaction: " + e.getMessage());
        }
    }
}