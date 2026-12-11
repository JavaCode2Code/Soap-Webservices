package com.scjp.soap.exception;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlType;

@XmlType(name = "PaymentProcessorFault", namespace = "http://amz.soap.scjp.com/")
@XmlAccessorType(XmlAccessType.FIELD)
public class PaymentProcessorFault {

    private String code;
    private String message;

    public PaymentProcessorFault() {
    }

    public PaymentProcessorFault(String message) {
        this("PAYMENT_PROCESSING_ERROR", message);
    }

    public PaymentProcessorFault(String code, String message) {
        this.code = code;
        this.message = message;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}