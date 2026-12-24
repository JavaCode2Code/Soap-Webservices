package com.scjp.client;


import com.scjp.soap.FirstPoint.generated.SumRequest;
import com.scjp.soap.FirstPoint.generated.SumResponse;
import com.scjp.soap.FirstPoint.generated.SumWSService;
import com.scjp.soap.FirstPoint.generated.SumWs;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.net.MalformedURLException;
import java.net.URL;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class JaxWsSumServiceClientApplicationTests {

    @Test
    void contextLoads() throws MalformedURLException {
        SumWSService service = new SumWSService(new URL("http://localhost:8080/services/sumService?wsdl"));
        SumWs sumPort=service.getSumWsPort();
        SumRequest request=new SumRequest();
        request.setNum1(10);
        request.setNum2(20);
        SumResponse response = sumPort.calculateSum(request);
        assertNotNull(response);
        assertEquals(30,response.getResult());
    }

}
