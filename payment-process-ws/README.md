# Payment Process SOAP Web Service

Spring Boot and Apache CXF SOAP web service for testing payment processing requests.

## Prerequisites

- Java 21
- Windows PowerShell or Command Prompt
- SoapUI (for SOAP testing)

## Start the Service

From the project directory, run:

```powershell
.\gradlew.bat bootRun
```

Wait until the application is listening on port `8080`.

## Service URLs

- WSDL: `http://localhost:8080/javafirstws/paymentProcessor?wsdl`
- SOAP endpoint: `http://localhost:8080/javafirstws/paymentProcessor`

## WS-Security Credentials

The endpoint requires a WS-Security Username Token.

| Username | Password |
|----------|----------|
| sateesh  | sateesh  |
| cxf      | cxf      |

The request must include a plain-text password. The default test credentials are:

```xml
<wsse:Username>sateesh</wsse:Username>
<wsse:Password
    Type="http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-username-token-profile-1.0#PasswordText">sateesh</wsse:Password>
```

## Testing in SoapUI

1. Create a new **SOAP Project**.
2. Enter this WSDL URL:

   ```text
   http://localhost:8080/javafirstws/paymentProcessor?wsdl
   ```

3. Open `processPayment` and add the following request.
4. Keep the SOAP endpoint as:

   ```text
   http://localhost:8080/javafirstws/paymentProcessor
   ```

### SOAP Request

```xml
<soapenv:Envelope
    xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
    xmlns:amz="http://amz.wsdlfirstapp.soap.scjp.com/"
    xmlns:wsse="http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-secext-1.0.xsd"
    xmlns:wsu="http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-utility-1.0.xsd">
   <soapenv:Header>
      <wsse:Security soapenv:mustUnderstand="1">
         <wsse:UsernameToken>
            <wsse:Username>sateesh</wsse:Username>
            <wsse:Password
                Type="http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-username-token-profile-1.0#PasswordText">sateesh</wsse:Password>
         </wsse:UsernameToken>
      </wsse:Security>
   </soapenv:Header>
   <soapenv:Body>
      <amz:processPayment>
         <paymentProcessorRequest>
            <creditCardInfo>
               <address>Test</address>
               <cardNumber>9088777676</cardNumber>
               <expiryDate>2002-09-24+06:00</expiryDate>
               <firstName>sat</firstName>
               <lastname>mee</lastname>
               <secCode>1233</secCode>
            </creditCardInfo>
            <amount>1000.9</amount>
         </paymentProcessorRequest>
      </amz:processPayment>
   </soapenv:Body>
</soapenv:Envelope>
```

## Expected Response

The service returns HTTP `200` and a successful SOAP response:

```xml
<soap:Envelope xmlns:soap="http://schemas.xmlsoap.org/soap/envelope/">
   <soap:Body>
      <ns2:processPaymentResponse
          xmlns:ns2="http://amz.wsdlfirstapp.soap.scjp.com/">
         <response>
            <result>true</result>
         </response>
      </ns2:processPaymentResponse>
   </soap:Body>
</soap:Envelope>
```

## Testing with PowerShell

Save the request XML in `request.xml`, then run:

```powershell
$headers = @{
    "Content-Type" = "text/xml; charset=utf-8"
}

$response = Invoke-WebRequest `
    -Uri "http://localhost:8080/javafirstws/paymentProcessor" `
    -Method Post `
    -Headers $headers `
    -InFile ".\request.xml" `
    -UseBasicParsing

$response.StatusCode
$response.Content
```

## Common Errors

- **Missing or invalid Username Token:** Return HTTP `500` or a SOAP security fault.
- **Wrong WSDL or endpoint URL:** Verify the `/javafirstws/paymentProcessor` context path.
- **Port 8080 already in use:** Stop the existing process or change `server.port` in `src/main/resources/application.properties`.
- **Service not starting:** Confirm Java 21 is installed and available to Gradle.
