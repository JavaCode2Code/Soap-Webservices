package com.scjp.soap.wsdlfirstapp;

import com.scjp.soap.wsdlfirstapp.generated.CreateOrdersRequest;
import com.scjp.soap.wsdlfirstapp.generated.GetOrderRequest;
import com.scjp.soap.wsdlfirstapp.generated.GetOrderResponse;
import com.scjp.soap.wsdlfirstapp.generated.Order;
import com.scjp.soap.wsdlfirstapp.ws.CustomerOrdersWsImpl;
import com.scjp.soap.wsdlfirstapp.ws.CustomerOrdersException;
import com.scjp.soap.wsdlfirstapp.ws.SiteHandler;
import jakarta.xml.soap.MessageFactory;
import jakarta.xml.ws.Endpoint;
import jakarta.xml.ws.soap.SOAPBinding;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigInteger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest
class WsdlfirstappApplicationTests {

    @Autowired
    private Endpoint endpoint;

    @Test
    void contextLoads() {
    }

    @Test
    void endpointRegistersSiteHandler() {
        SOAPBinding binding = (SOAPBinding) endpoint.getBinding();

        assertEquals(1, binding.getHandlerChain().size());
        assertEquals(SiteHandler.class, binding.getHandlerChain().get(0).getClass());
    }

    @Test
    void saajMessageFactoryIsAvailable() throws Exception {
        MessageFactory.newInstance();
    }

    @Test
    void getOrdersUsesCustomerIdFromRequest() throws Exception {
        CustomerOrdersWsImpl service = new CustomerOrdersWsImpl();
        GetOrderRequest request = new GetOrderRequest();
        request.setCustomerId(BigInteger.ONE);

        GetOrderResponse response = service.getOrders(request);

        assertEquals(1, response.getOrder().size());
        assertEquals(BigInteger.ONE, response.getOrder().get(0).getId());
    }

    @Test
    void getOrdersThrowsFaultForUnknownCustomer() {
        CustomerOrdersWsImpl service = new CustomerOrdersWsImpl();
        GetOrderRequest request = new GetOrderRequest();
        request.setCustomerId(BigInteger.TEN);

        CustomerOrdersException exception = assertThrows(CustomerOrdersException.class,
                () -> service.getOrders(request));

        assertEquals("CUSTOMER_NOT_FOUND", exception.getFaultInfo().getErrorCode());
    }

    @Test
    void createOrdersAddsOrderToRequestedCustomer() throws Exception {
        CustomerOrdersWsImpl service = new CustomerOrdersWsImpl();
        Order order = new Order();
        order.setId(BigInteger.TWO);
        CreateOrdersRequest createRequest = new CreateOrdersRequest();
        createRequest.setCustomerId(BigInteger.TEN);
        createRequest.setOrder(order);

        service.createOrders(createRequest);

        GetOrderRequest getRequest = new GetOrderRequest();
        getRequest.setCustomerId(BigInteger.TEN);
        assertEquals(order, service.getOrders(getRequest).getOrder().get(0));
    }
}
