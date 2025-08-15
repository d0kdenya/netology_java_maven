package com.example.payment;

import com.example.logger.Logger;

import java.util.Scanner;

public class ConsolePaymentProcessor implements PaymentProcessor {
    private final Logger logger = Logger.getInstance();

    @Override
    public boolean charge(int amountCents) {
        logger.log("Оплата к списанию: " + (amountCents / 100) + "." + String.format("%02d", amountCents % 100) + "₽");
        System.out.print("Подтвердить оплату? (y/n): ");
        Scanner sc = new Scanner(System.in);
        String ans = sc.nextLine().trim().toLowerCase();
        boolean ok = ans.startsWith("y");
        logger.log(ok ? "Оплата подтверждена" : "Оплата отклонена");
        return ok;
    }
}
