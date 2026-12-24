package com.scjp.ws.service;

import com.scjp.ws.dto.SumRequest;
import com.scjp.ws.dto.SumResponse;

public class SumWSImpl implements SumWS {

    @Override
    public SumResponse calculateSum(SumRequest request) {
        int result = request.getNum1() + request.getNum2();
        SumResponse response = new SumResponse();
        response.setResult(result);
        return response;
    }

}
