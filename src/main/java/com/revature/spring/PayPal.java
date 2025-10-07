package com.revature.spring;

public class PayPal implements PaymentService {
    @Override
    public void payMethodChosen() {
        System.out.println("Payment method chosen is PayPal" );
    }
    
}
