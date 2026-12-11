package org.example;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary //default to use for DI
public class UpiService implements PaymentService{
    @Override
    public void pay() {
        System.out.println("Upi Payment Done");
    }
}
