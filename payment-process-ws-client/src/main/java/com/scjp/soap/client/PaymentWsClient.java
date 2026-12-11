package com.scjp.soap.client;

import com.scjp.soap.FirstPoint.generated.PaymentProcessor;
import com.scjp.soap.FirstPoint.generated.PaymentProcessorImplService;
import com.scjp.soap.FirstPoint.generated.PaymentProcessorRequest;
import com.scjp.soap.FirstPoint.generated.PaymentProcessorResponse;
import org.apache.cxf.endpoint.Client;
import org.apache.cxf.endpoint.Endpoint;
import org.apache.cxf.frontend.ClientProxy;
import org.apache.cxf.ws.security.wss4j.WSS4JOutInterceptor;
import org.apache.wss4j.dom.WSConstants;
import org.apache.wss4j.dom.handler.WSHandlerConstants;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

public class PaymentWsClient {
    public static void main(String[] args) throws MalformedURLException {
        PaymentProcessorImplService service = new PaymentProcessorImplService(
                new URL("http://localhost:8080/javafirstws/paymentProcessor?wsdl"));


        PaymentProcessor processor = service.getPaymentProcessorImplPort();
        Client client = ClientProxy.getClient(processor);
        Endpoint endpoint = client.getEndpoint();

        Map<String, Object> props = new HashMap<>();

        props.put(WSHandlerConstants.ACTION ,WSHandlerConstants.USERNAME_TOKEN);
        props.put(WSHandlerConstants.USER,"cxf");
        props.put(WSHandlerConstants.PASSWORD_TYPE, WSConstants.PW_TEXT);
        props.put(WSHandlerConstants.PW_CALLBACK_CLASS, UTPasswordCallback.class.getName());
        WSS4JOutInterceptor interceptor = new WSS4JOutInterceptor(props);

        endpoint.getOutInterceptors().add(interceptor);

        PaymentProcessorResponse response =
                processor.processPayment(new PaymentProcessorRequest());

        System.out.println("PaymentProcessor Response: " + response.isResult());
    }
}
