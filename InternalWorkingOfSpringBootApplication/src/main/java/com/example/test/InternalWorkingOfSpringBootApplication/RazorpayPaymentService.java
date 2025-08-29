package com.example.test.InternalWorkingOfSpringBootApplication;

import org.springframework.stereotype.Component;

@Component
public class RazorpayPaymentService {
    public String pay(){
        String payment = "Razorpay Payment";
        System.out.println("Payment done : "+ payment);
        return payment;
    }
}
