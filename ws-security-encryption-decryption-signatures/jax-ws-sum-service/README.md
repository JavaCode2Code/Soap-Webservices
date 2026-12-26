# JAX-WS Sum Service

A Spring Boot and Apache CXF SOAP web service that adds two integers.

## Technology

- Java 21
- Spring Boot 4.2.1
- Apache CXF 4.2.x
- Gradle

## Run the service

```powershell
.\gradlew.bat bootRun
```

The application starts on Spring Boot's default port (`8080`).

- Home page: http://localhost:8080/
- SOAP endpoint: http://localhost:8080/services/sumService
- WSDL: http://localhost:8080/services/sumService?wsdl

## SOAP message logging

Apache CXF's `LoggingFeature` is enabled on the `sumService` endpoint. Incoming
and outgoing SOAP messages are written to the application log when the service
runs. Message bodies may contain sensitive data, so avoid sending secrets in
requests when logging is enabled.

## SOAP operation

The service exposes `calculateSum` on `SumWs`.

| Request field | Java type | Description |
|---|---|---|
| `num1` | `int` | First integer |
| `num2` | `int` | Second integer |

The response contains an integer `result`.

### SOAP request

Use the namespace and element names returned by the WSDL if they differ in your generated client.

```xml
<soapenv:Envelope
    xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
    xmlns:ser="http://service.ws.scjp.com/">
  <soapenv:Header/>
  <soapenv:Body>
    <ser:calculateSum>
      <arg0>
        <num1>10</num1>
        <num2>20</num2>
      </arg0>
    </ser:calculateSum>
  </soapenv:Body>
</soapenv:Envelope>
```

Expected response:

```xml
<soap:Envelope
    xmlns:soap="http://schemas.xmlsoap.org/soap/envelope/">
  <soap:Body>
    <ns2:calculateSumResponse xmlns:ns2="http://service.ws.scjp.com/">
      <response>
        <result>30</result>
      </response>
    </ns2:calculateSumResponse>
  </soap:Body>
</soap:Envelope>
```

## Test data

| `num1` | `num2` | Expected `result` |
|---:|---:|---:|
| 10 | 20 | 30 |
| -5 | 5 | 0 |
| 0 | 0 | 0 |
| 100 | 250 | 350 |
| -100 | -50 | -150 |

The implementation adds the two values directly and uses Java `int` arithmetic.

## Test with PowerShell

Save the SOAP XML shown above as `request.xml`, then run:

```powershell
Invoke-RestMethod `
  -Uri "http://localhost:8080/services/sumService" `
  -Method Post `
  -ContentType "text/xml; charset=utf-8" `
  -InFile ".\request.xml"
```

## Run tests

```powershell
.\gradlew.bat test
```
