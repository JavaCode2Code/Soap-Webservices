package com.scjp.client;


import com.scjp.client.handler.PasswordCallbackHandler;
import com.scjp.soap.FirstPoint.generated.*;
import org.apache.cxf.endpoint.Client;
import org.apache.cxf.endpoint.Endpoint;
import org.apache.cxf.frontend.ClientProxy;
import org.apache.cxf.ws.security.wss4j.WSS4JInInterceptor;
import org.apache.cxf.ws.security.wss4j.WSS4JOutInterceptor;
import org.apache.wss4j.dom.WSConstants;
import org.apache.wss4j.dom.handler.WSHandlerConstants;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class JaxWsSumServiceClientApplicationTests {

    @Test
    void contextLoads() throws MalformedURLException {
        SumWSService service = new SumWSService(new URL("http://localhost:8080/services/sumService?wsdl"));
        SumWs sumPort=service.getSumWsPort();
        Client client = ClientProxy.getClient(sumPort);
        Endpoint endpoint = client.getEndpoint();

        HashMap<String, Object> outProps = new HashMap<>();
        outProps.put(WSHandlerConstants.ACTION, "UsernameToken Timestamp Signature Encrypt");
        outProps.put(WSHandlerConstants.USER, "sumuser");
        outProps.put(WSHandlerConstants.PASSWORD_TYPE, WSConstants.PW_TEXT);
        outProps.put(WSHandlerConstants.PW_CALLBACK_CLASS, PasswordCallbackHandler.class.getName());
        outProps.put(WSHandlerConstants.ENCRYPTION_USER, "myservicekey");
        outProps.put(WSHandlerConstants.ENC_PROP_FILE, "etc/clientKeystore.properties");
        outProps.put(WSHandlerConstants.ENCRYPTION_PARTS,"{Element}{http://www.w3.org/2000/09/xmldsig#}Signature;{Content}{http://schemas.xmlsoap.org/soap/envelope/}Body");
        outProps.put(WSHandlerConstants.SIGNATURE_USER, "myclientkey");
        outProps.put(WSHandlerConstants.SIG_PROP_FILE, "etc/clientKeystore.properties");
        outProps.put(WSHandlerConstants.SIGNATURE_PARTS,"{Element}{http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-utility-1.0.xsd}Timestamp;{Element}{http://schemas.xmlsoap.org/soap/envelope/}Body");
        outProps.put("timeToLive", "30");
        WSS4JOutInterceptor wssOut = new WSS4JOutInterceptor(outProps);
        endpoint.getOutInterceptors().add(wssOut);

        HashMap<String, Object> inProps = new HashMap<>();
        inProps.put(WSHandlerConstants.ACTION, "Encrypt Signature Timestamp");
        inProps.put(WSHandlerConstants.DEC_PROP_FILE, "etc/clientKeystore.properties");
        inProps.put(WSHandlerConstants.PW_CALLBACK_CLASS, PasswordCallbackHandler.class.getName());
        inProps.put(WSHandlerConstants.SIG_PROP_FILE, "etc/clientKeystore.properties");
        outProps.put("timeToLive", "30");


        WSS4JInInterceptor wssIn = new WSS4JInInterceptor(inProps);
        endpoint.getInInterceptors().add(wssIn);

        SumRequest request=new SumRequest();
        request.setNum1(10);
        request.setNum2(20);
        SumResponse response = sumPort.calculateSum(request);
        assertNotNull(response);
        assertEquals(30,response.getResult());
    }

}
