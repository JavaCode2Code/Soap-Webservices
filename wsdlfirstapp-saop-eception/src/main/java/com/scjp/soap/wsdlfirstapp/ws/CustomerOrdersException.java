package com.scjp.soap.wsdlfirstapp.ws;

import com.scjp.soap.wsdlfirstapp.generated.CustomerOrdersFault;
import com.scjp.soap.wsdlfirstapp.generated.CustomerOrdersFault_Exception;

public class CustomerOrdersException extends CustomerOrdersFault_Exception {
    public CustomerOrdersException(String errorCode, String message) {
        super(message, createFault(errorCode, message));
    }

    private static CustomerOrdersFault createFault(String errorCode, String message) {
        CustomerOrdersFault fault = new CustomerOrdersFault();
        fault.setErrorCode(errorCode);
        fault.setMessage(message);
        return fault;
    }
}
