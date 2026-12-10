package com.scjp.soap.wsdlfirstapp.ws;

import com.scjp.soap.wsdlfirstapp.generated.*;
import jakarta.jws.WebService;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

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
    public GetOrderResponse getOrders(GetOrderRequest parameters) {
        Objects.requireNonNull(parameters, "parameters must not be null");
        BigInteger customerId = Objects.requireNonNull(parameters.getCustomerId(), "customerId must not be null");
        List<Order> orders = customerOrders.get(customerId);
        GetOrderResponse response = new GetOrderResponse();
        if (orders != null) {
            response.getOrder().addAll(orders);
        }
        return response;
    }

    @Override
    public CreateOrdersResponse createOrders(CreateOrdersRequest request) {
        Objects.requireNonNull(request, "request must not be null");
        BigInteger customerId = Objects.requireNonNull(request.getCustomerId(), "customerId must not be null");
        Order order = Objects.requireNonNull(request.getOrder(), "order must not be null");
        List<Order> orders = customerOrders.computeIfAbsent(customerId, ignored -> new ArrayList<>());
        orders.add(order);
        CreateOrdersResponse response = new CreateOrdersResponse();
        response.setResult(true);
        return response;
    }

    @Override
    public DeleteOrdersResponse deleteOrders(DeleteOrdersRequest request) {
        Objects.requireNonNull(request, "request must not be null");
        BigInteger customerId = Objects.requireNonNull(request.getCustomerId(), "customerId must not be null");
        BigInteger orderId = Objects.requireNonNull(request.getOrderId(), "orderId must not be null");

        DeleteOrdersResponse response = new DeleteOrdersResponse();
        List<Order> orders = customerOrders.get(customerId);
        if (orders == null) {
            response.setResult(false);
            return response;
        }

        boolean removed = orders.removeIf(order -> order.getId() != null && order.getId().equals(orderId));
        response.setResult(removed);
        return response;
    }
}
