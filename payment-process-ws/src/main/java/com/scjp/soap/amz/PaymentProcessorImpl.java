package com.scjp.soap.amz;

import com.scjp.soap.dto.PaymentProcessorRequest;
import com.scjp.soap.dto.PaymentProcessorResponse;

public class PaymentProcessorImpl implements PaymentProcessor{
    @Override
    public PaymentProcessorResponse processPayment(PaymentProcessorRequest request) {
        PaymentProcessorResponse paymentProcessorResponse = new PaymentProcessorResponse();
        // Business Logic or a call to a Business Logic Class Goes Here.
        paymentProcessorResponse.setResult(true);
        return paymentProcessorResponse;
    }
}
