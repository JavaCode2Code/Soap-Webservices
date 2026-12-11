# Payment Process SOAP Web Service

A Java 21 and Spring Boot 4.2 SOAP web service built with Apache CXF. The service exposes a bottom-up JAX-WS `processPayment` operation and protects it with a WSS4J Username Token interceptor.

## Technology

- Spring Boot 4.2.0
- Apache CXF 4.2.4
- JAX-WS / Jakarta XML Web Services
- WSS4J Username Token security
- Gradle Wrapper
- Java 21

## Project Structure

```text
src/main/java/com/scjp/soap/
├── WsdlBottomUPApplication.java       # Spring Boot entry point
├── amz/
│   ├── PaymentProcessor.java          # JAX-WS service interface
│   └── PaymentProcessorImpl.java      # Service implementation
├── config/
│   ├── WebServiceConfig.java          # CXF endpoint and WS-Security setup
│   ├── UTPasswordCallback.java        # Username/password lookup
│   └── SiteHandler.java               # SOAP handler
└── dto/
    ├── CreditCardInfo.java
    ├── PaymentProcessorRequest.java
    └── PaymentProcessorResponse.java
```

## Prerequisites

- JDK 21
- Windows PowerShell or Command Prompt
- Optional: SoapUI or another SOAP client

## Build and Run

From the project directory:

```powershell
# Build and run tests
.\gradlew.bat clean build

# Start the application
.\gradlew.bat bootRun
```

The application can also be started from the generated executable JAR:

```powershell
java -jar build\libs\payment-process-ws-0.0.1-SNAPSHOT.jar
```

The service listens on port `8080` by default.

## Service URLs

- WSDL: `http://localhost:8080/javafirstws/paymentProcessor?wsdl`
- SOAP endpoint: `http://localhost:8080/javafirstws/paymentProcessor`
- Service name: `PaymentProcessorImplService`
- Operation: `processPayment`
- WSDL target namespace: `http://amz.soap.scjp.com/`

## WS-Security Credentials

The inbound interceptor accepts only a Username Token. Passwords are plain text and the credentials are currently defined in `UTPasswordCallback`:

| Username | Password |
|----------|----------|
| `sateesh` | `sateesh` |
| `cxf` | `cxf` |

These credentials are intended for development/testing only.

## SOAP Request

Include a WSS4J Username Token in the SOAP header, then send the following request to the endpoint:

```xml
<soapenv:Envelope
    xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
    xmlns:amz="http://amz.soap.scjp.com/"
    xmlns:wsse="http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-secext-1.0.xsd">
  <soapenv:Header>
    <wsse:Security soapenv:mustUnderstand="1">
      <wsse:UsernameToken>
        <wsse:Username>sateesh</wsse:Username>
        <wsse:Password
          Type="http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-username-token-profile-1.0#PasswordText">sateesh</wsse:Password>
      </wsse:UsernameToken>
    </wsse:Security>
     <SiteName>Google</SiteName>
     
  </soapenv:Header>
  <soapenv:Body>
    <amz:processPayment>
      <paymentProcessorRequest>
        <creditCardInfo>
          <address>123 Test Street</address>
          <cardNumber>4111111111111111</cardNumber>
          <expiryDate>2030-12-31T23:59:59Z</expiryDate>
          <firstName>Sat</firstName>
          <lastname>Mee</lastname>
          <secCode>1233</secCode>
        </creditCardInfo>
        <amount>1000.9</amount>
      </paymentProcessorRequest>
    </amz:processPayment>
  </soapenv:Body>
</soapenv:Envelope>
```

### Request Fields

`PaymentProcessorRequest`:

| Field | Type | Description |
|-------|------|-------------|
| `creditCardInfo` | `CreditCardInfo` | Required credit-card and customer details |
| `amount` | `double` | Required; must be a finite number greater than zero |

`CreditCardInfo`:

| Field | Type |
|-------|------|
| `address` | `string` |
| `cardNumber` | `string` |
| `expiryDate` | `dateTime` |
| `firstName` | `string` |
| `lastname` | `string` |
| `secCode` | `string` |

## Expected Response

The current implementation always returns `result=true`; it does not perform payment authorization or card validation:

```xml
<soap:Envelope xmlns:soap="http://schemas.xmlsoap.org/soap/envelope/">
  <soap:Body>
    <ns2:processPaymentResponse xmlns:ns2="http://amz.soap.scjp.com/">
      <response>
        <result>true</result>
      </response>
    </ns2:processPaymentResponse>
  </soap:Body>
</soap:Envelope>
```

## Custom SOAP Fault

Invalid payment requests return a custom `PaymentProcessorException` mapped to the `PaymentProcessorFault` SOAP fault:

- Missing payment request
- Missing `creditCardInfo`
- Missing or non-positive `amount`
- Missing card number or invalid 12–19 digit format
- Missing or expired card expiry date
- Missing card holder first or last name
- Invalid 3–4 digit security code

Validation fault codes include `REQUEST_REQUIRED`, `INVALID_AMOUNT`, `CARD_INFO_REQUIRED`, `CARD_NUMBER_REQUIRED`, `INVALID_CARD_NUMBER`, `EXPIRY_DATE_REQUIRED`, `CARD_EXPIRED`, `FIRST_NAME_REQUIRED`, `LAST_NAME_REQUIRED`, and `INVALID_SECURITY_CODE`.

The fault details contain:

```xml
<PaymentProcessorFault>
  <code>PAYMENT_PROCESSING_ERROR</code>
  <message>Payment amount must be greater than zero.</message>
</PaymentProcessorFault>
```

The fault classes are in `src/main/java/com/scjp/soap/exception/` and use the WSDL namespace `http://amz.soap.scjp.com/`.

## Testing with SoapUI

1. Create a new **SOAP Project**.
2. Import `http://localhost:8080/javafirstws/paymentProcessor?wsdl`.
3. Open `processPayment`.
4. Set the endpoint to `http://localhost:8080/javafirstws/paymentProcessor`.
5. Replace the sample values and add the `WS-Security` Username Token shown above.

## Testing with PowerShell

Save the SOAP request as `request.xml`, then run:

```powershell
$response = Invoke-WebRequest `
  -Uri "http://localhost:8080/javafirstws/paymentProcessor" `
  -Method Post `
  -ContentType "text/xml; charset=utf-8" `
  -InFile ".\request.xml" `
  -UseBasicParsing

$response.StatusCode
$response.Content
```

## Tests

Run the test suite with:

```powershell
.\gradlew.bat test
```

The Spring context test is in `src/test/java/com/scjp/soap/WsdlBottomUPApplicationTests.java`.

## Common Issues

- **Missing or invalid Username Token:** The request is rejected by the WSS4J inbound security interceptor.
- **Unknown namespace:** Use `http://amz.soap.scjp.com/`, as shown in the generated WSDL.
- **Wrong context path:** The endpoint is `/javafirstws/paymentProcessor`.
- **Port already in use:** Stop the process using port `8080` or set `server.port` in `application.properties`.
- **Service does not start:** Confirm JDK 21 is installed and active in the Gradle toolchain.