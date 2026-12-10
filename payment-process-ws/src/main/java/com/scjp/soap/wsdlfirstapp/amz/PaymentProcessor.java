package com.scjp.soap.wsdlfirstapp.amz;

import com.scjp.soap.wsdlfirstapp.dto.PaymentProcessorRequest;
import com.scjp.soap.wsdlfirstapp.dto.PaymentProcessorResponse;
import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebResult;
import jakarta.jws.WebService;


@WebService(name = "PaymentProcessor")
public interface PaymentProcessor {

    @WebMethod
    public @WebResult(name = "response") PaymentProcessorResponse processPayment(
            @WebParam(name = "paymentProcessorRequest") PaymentProcessorRequest paymentProcessorRequest);
}