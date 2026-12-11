package org.example;

import org.springframework.stereotype.Component;

@Component
public class CardService implements PaymentService{
    @Override
    public void pay() {
        System.out.println("Card Payment Done");
    }
}
