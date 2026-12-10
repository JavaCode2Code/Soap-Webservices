package com.scjp.soap.client;

import com.scjp.soap.wsdlfirstapp.generated.*;

import java.math.BigInteger;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;

public class CustomerOrderWsClient {


    public static void main(String[] args) throws MalformedURLException {
       // try {
            CustomerOrdersWsImplService service = new CustomerOrdersWsImplService(
                    new URL("http://localhost:8080/javafirstws/customerOrdersService?wsdl"));
            CustomerOrdersPortType customerOrdersWsImplPort = service.getCustomerOrdersWsImplPort();

            GetOrderRequest request = new GetOrderRequest();
            request.setCustomerId(BigInteger.valueOf(1));
            GetOrderResponse response = customerOrdersWsImplPort.getOrders(request);
            List<Order> orders = response.getOrder();
            System.out.println("Number of orders for the customer are:" + orders.size());
/*            for (Order order : orders) {
                List<Product> products = order.getProduct();
                for (Product product : products) {
                    System.out.println("Product Description: " + product.getDescription());
                    System.out.println("Product quantity: " + product.getQuantity());

                }
            }*/
      /*  } catch (MalformedURLException ex) {
            ex.printStackTrace();
        }*/
    }
}
