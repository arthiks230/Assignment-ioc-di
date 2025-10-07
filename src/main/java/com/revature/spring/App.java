package com.revature.spring;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationcontext.xml");

        PaymentProcessor processor1 = context.getBean("paymentService1", PaymentProcessor.class);
        processor1.processPayment();

        PaymentProcessor processor2 = context.getBean("paymentService2", PaymentProcessor.class);
        processor2.processPayment();
    }
}
