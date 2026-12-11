# Customer Orders SOAP Service

## Run the service

Start the application with `./gradlew bootRun` (Windows: `.\gradlew.bat bootRun`).
The SOAP endpoint is:

```text
http://localhost:8080/javafirstws/customerOrdersService
```

The WSDL is available at
`http://localhost:8080/javafirstws/customerOrdersService?wsdl`.
The `javafirstws` context path comes from `server.servlet.context-path` in
`application.properties`.

For each request, set `Content-Type` to `text/xml; charset=utf-8` and use the
SOAPAction shown below. The examples use the service namespace
`http://ws.wsdlfirstapp.soap.scjp.com/`.

## Initial test data

The service starts with customer `1` having this order:

| Customer ID | Order ID | Product ID | Description | Quantity |
|---:|---:|---|---|---:|
| 1 | 1 | 1 | Nothing | 3 |

Data is held in memory; creating or deleting orders only affects the current
application run.

## Get orders

SOAPAction: `http://ws.wsdlfirstapp.soap.scjp.com/getOrders`

Send this body with `customerId` `1` to retrieve the initial order:

```xml
<soap:Envelope xmlns:soap="http://schemas.xmlsoap.org/soap/envelope/"
               xmlns:tns="http://ws.wsdlfirstapp.soap.scjp.com/">
  <soap:Header/>
  <soap:Body>
    <tns:getOrderRequest>
      <customerId>1</customerId>
    </tns:getOrderRequest>
  </soap:Body>
</soap:Envelope>
```

Use customer ID `999` to test a customer with no orders; the response contains
no `order` elements.

## Create an order

SOAPAction: `http://ws.wsdlfirstapp.soap.scjp.com/createOrders`

This creates order `2` for customer `10`:

```xml
<soap:Envelope xmlns:soap="http://schemas.xmlsoap.org/soap/envelope/"
               xmlns:tns="http://ws.wsdlfirstapp.soap.scjp.com/">
  <soap:Header/>
  <soap:Body>
    <tns:createOrdersRequest>
      <customerId>10</customerId>
      <order>
        <id>2</id>
        <product>
          <id>SKU-100</id>
          <description>Sample product</description>
          <quantity>3</quantity>
        </product>
      </order>
    </tns:createOrdersRequest>
  </soap:Body>
</soap:Envelope>
```

The response result should be `true`. Call `getOrders` with customer ID `10` to
confirm that the order was added.

## Delete an order

SOAPAction: `http://ws.wsdlfirstapp.soap.scjp.com/deleteOrders`

Send this body to delete order `2` for customer `10`:

```xml
<soap:Envelope xmlns:soap="http://schemas.xmlsoap.org/soap/envelope/"
               xmlns:tns="http://ws.wsdlfirstapp.soap.scjp.com/">
  <soap:Header/>
  <soap:Body>
    <tns:deleteOrdersRequest>
      <customerId>10</customerId>
      <orderId>2</orderId>
    </tns:deleteOrdersRequest>
  </soap:Body>
</soap:Envelope>
```

The response result should be `true` when the order exists and `false` when it
does not.

## Custom `SiteName` SOAP header

To test `SiteHandler`, add a header such as this to the SOAP envelope (instead
of the empty `soap:Header` shown above):

```xml
<soap:Header>
  <tns:SiteName>Example Client</tns:SiteName>
</soap:Header>
```

The handler logs the `SiteName` value for inbound requests. The current endpoint
configuration must include `new SiteHandler()` in its handler chain for this
header to reach the custom handler.

## Custom SOAP fault

The service exposes a `CustomerOrdersFault` SOAP fault for invalid requests,
unknown customers, and unknown orders. Fault details contain `errorCode` and
`message` values:

| Error code | Condition |
|---|---|
| `INVALID_REQUEST` | Missing customer ID or order data |
| `CUSTOMER_NOT_FOUND` | Customer has no orders |
| `ORDER_NOT_FOUND` | Order ID does not exist for the customer |
