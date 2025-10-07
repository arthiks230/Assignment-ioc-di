package com.revature.spring;

public class CreditCard implements PaymentService {
    @Override
    public void payMethodChosen() {
        System.out.println("Payment method chosen credit card");
    }


}
