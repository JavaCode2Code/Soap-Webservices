package com.scjp.soap.wsdlfirstapp;

import com.scjp.soap.wsdlfirstapp.generated.CreateOrdersRequest;
import com.scjp.soap.wsdlfirstapp.generated.GetOrderRequest;
import com.scjp.soap.wsdlfirstapp.generated.GetOrderResponse;
import com.scjp.soap.wsdlfirstapp.generated.Order;
import com.scjp.soap.wsdlfirstapp.ws.CustomerOrdersWsImpl;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigInteger;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
class WsdlfirstappApplicationTests {

    @Test
    void contextLoads() {
    }

    @Test
    void getOrdersUsesCustomerIdFromRequest() {
        CustomerOrdersWsImpl service = new CustomerOrdersWsImpl();
        GetOrderRequest request = new GetOrderRequest();
        request.setCustomerId(BigInteger.ONE);

        GetOrderResponse response = service.getOrders(request);

        assertEquals(1, response.getOrder().size());
        assertEquals(BigInteger.ONE, response.getOrder().get(0).getId());
    }

    @Test
    void getOrdersReturnsEmptyListForUnknownCustomer() {
        CustomerOrdersWsImpl service = new CustomerOrdersWsImpl();
        GetOrderRequest request = new GetOrderRequest();
        request.setCustomerId(BigInteger.TEN);

        GetOrderResponse response = service.getOrders(request);

        assertEquals(0, response.getOrder().size());
    }

    @Test
    void createOrdersAddsOrderToRequestedCustomer() {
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
