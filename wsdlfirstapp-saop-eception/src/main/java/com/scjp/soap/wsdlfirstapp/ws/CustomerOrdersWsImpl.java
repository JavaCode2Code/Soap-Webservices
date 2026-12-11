package com.scjp.soap.wsdlfirstapp.ws;

import com.scjp.soap.wsdlfirstapp.generated.*;
import jakarta.jws.WebService;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@WebService(endpointInterface = "com.scjp.soap.wsdlfirstapp.generated.CustomerOrdersPortType")
public class CustomerOrdersWsImpl implements CustomerOrdersPortType {
    Map<BigInteger, List<Order>> customerOrders = new HashMap<>();

    public CustomerOrdersWsImpl() {
        init();
    }

    public void init() {
        List<Order> orders = new ArrayList<>();
        Order order = new Order();
        order.setId(BigInteger.valueOf(1));
        Product product = new Product();
        product.setId("1");
        product.setDescription("Nothing");
        product.setQuantity(BigInteger.valueOf(3));
        order.getProduct().add(product);
        orders.add(order);

        customerOrders.put(BigInteger.ONE, orders);
    }

    @Override
    public GetOrderResponse getOrders(GetOrderRequest parameters) throws CustomerOrdersException {
        if (parameters == null || parameters.getCustomerId() == null) {
            throw new CustomerOrdersException("INVALID_REQUEST", "customerId must not be null");
        }
        BigInteger customerId = parameters.getCustomerId();
        List<Order> orders = customerOrders.get(customerId);
        if (orders == null) {
            throw new CustomerOrdersException("CUSTOMER_NOT_FOUND",
                    "Customer not found: " + customerId);
        }
        GetOrderResponse response = new GetOrderResponse();
        response.getOrder().addAll(orders);
        return response;
    }

    @Override
    public CreateOrdersResponse createOrders(CreateOrdersRequest request) throws CustomerOrdersException {
        if (request == null || request.getCustomerId() == null) {
            throw new CustomerOrdersException("INVALID_REQUEST", "customerId must not be null");
        }
        if (request.getOrder() == null) {
            throw new CustomerOrdersException("INVALID_REQUEST", "order must not be null");
        }
        BigInteger customerId = request.getCustomerId();
        Order order = request.getOrder();
        List<Order> orders = customerOrders.computeIfAbsent(customerId, ignored -> new ArrayList<>());
        orders.add(order);
        CreateOrdersResponse response = new CreateOrdersResponse();
        response.setResult(true);
        return response;
    }

    @Override
    public DeleteOrdersResponse deleteOrders(DeleteOrdersRequest request) throws CustomerOrdersException {
        if (request == null || request.getCustomerId() == null) {
            throw new CustomerOrdersException("INVALID_REQUEST", "customerId must not be null");
        }
        if (request.getOrderId() == null) {
            throw new CustomerOrdersException("INVALID_REQUEST", "orderId must not be null");
        }
        BigInteger customerId = request.getCustomerId();
        BigInteger orderId = request.getOrderId();

        DeleteOrdersResponse response = new DeleteOrdersResponse();
        List<Order> orders = customerOrders.get(customerId);
        if (orders == null) {
            throw new CustomerOrdersException("CUSTOMER_NOT_FOUND",
                    "Customer not found: " + customerId);
        }

        boolean removed = orders.removeIf(order -> order.getId() != null && order.getId().equals(orderId));
        if (!removed) {
            throw new CustomerOrdersException("ORDER_NOT_FOUND",
                    "Order not found: " + orderId + " for customer " + customerId);
        }
        response.setResult(true);
        return response;
    }
}
