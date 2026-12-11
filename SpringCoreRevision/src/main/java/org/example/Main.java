package org.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {

    @Autowired // for dependency injection
    @Qualifier("cardService") //if you want to use selected bean;
    private static PaymentService paymentService;

    static void main() {
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        CardService cardService =  context.getBean(CardService.class);
        cardService.pay();
    }
}
