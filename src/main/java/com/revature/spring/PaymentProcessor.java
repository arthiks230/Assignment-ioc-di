package com.revature.spring;

public class PaymentProcessor {

    private PaymentService paymentService;
    
    public PaymentProcessor(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    public void processPayment() {
        paymentService.payMethodChosen();
    }



}
