package com.scjp.soap.amz;

import com.scjp.soap.dto.PaymentProcessorRequest;
import com.scjp.soap.dto.PaymentProcessorResponse;
import com.scjp.soap.exception.PaymentProcessorException;
import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebResult;
import jakarta.jws.WebService;


@WebService(name = "PaymentProcessor")
public interface PaymentProcessor {

    @WebMethod
    public @WebResult(name = "response") PaymentProcessorResponse processPayment(
            @WebParam(name = "paymentProcessorRequest") PaymentProcessorRequest paymentProcessorRequest)
            throws PaymentProcessorException;

}