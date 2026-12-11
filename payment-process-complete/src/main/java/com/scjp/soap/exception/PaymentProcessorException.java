package com.scjp.soap.exception;

import jakarta.xml.ws.WebFault;

@WebFault(name = "PaymentProcessorFault", targetNamespace = "http://amz.soap.scjp.com/")
public class PaymentProcessorException extends Exception {

    private final PaymentProcessorFault faultInfo;

    public PaymentProcessorException(String message) {
        super(message);
        this.faultInfo = new PaymentProcessorFault(message);
    }

    public PaymentProcessorException(String code, String message) {
        super(message);
        this.faultInfo = new PaymentProcessorFault(code, message);
    }

    public PaymentProcessorFault getFaultInfo() {
        return faultInfo;
    }
}
