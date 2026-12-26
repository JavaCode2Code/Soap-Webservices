package com.scjp.ws.service;


import com.scjp.ws.dto.SumRequest;
import com.scjp.ws.dto.SumResponse;
import jakarta.jws.WebParam;
import jakarta.jws.WebResult;
import jakarta.jws.WebService;

@WebService(name = "SumWs")
public interface SumWS {
    @WebResult(name = "response")
    SumResponse calculateSum(@WebParam SumRequest request);
}
