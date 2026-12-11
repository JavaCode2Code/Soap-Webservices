package com.scjp.soap;

import com.scjp.soap.amz.PaymentProcessorImpl;
import com.scjp.soap.dto.CreditCardInfo;
import com.scjp.soap.dto.PaymentProcessorRequest;
import com.scjp.soap.dto.PaymentProcessorResponse;
import com.scjp.soap.exception.PaymentProcessorException;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Calendar;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
class WsdlBottomUPApplicationTests {

    private final PaymentProcessorImpl paymentProcessor = new PaymentProcessorImpl();

    @Test
    void contextLoads() {
    }

    @Test
    void processPaymentReturnsSuccessForValidRequest() throws PaymentProcessorException {
        PaymentProcessorRequest request = validRequest();

        PaymentProcessorResponse response = paymentProcessor.processPayment(request);

        assertTrue(response.isResult());
    }

    @Test
    void processPaymentRejectsExpiredCard() {
        PaymentProcessorRequest request = validRequest();
        request.getCreditCardInfo().setExpiryDate(expiryDate(2020));

        PaymentProcessorException exception = assertThrows(
                PaymentProcessorException.class,
                () -> paymentProcessor.processPayment(request));

        assertEquals("CARD_EXPIRED", exception.getFaultInfo().getCode());
    }

    @Test
    void processPaymentRejectsInvalidAmount() {
        PaymentProcessorRequest request = validRequest();
        request.setAmount(0.0);

        PaymentProcessorException exception = assertThrows(
                PaymentProcessorException.class,
                () -> paymentProcessor.processPayment(request));

        assertEquals("INVALID_AMOUNT", exception.getFaultInfo().getCode());
    }

    @Test
    void processPaymentRejectsInvalidCardNumber() {
        PaymentProcessorRequest request = validRequest();
        request.getCreditCardInfo().setCardNumber("123");

        PaymentProcessorException exception = assertThrows(
                PaymentProcessorException.class,
                () -> paymentProcessor.processPayment(request));

        assertEquals("INVALID_CARD_NUMBER", exception.getFaultInfo().getCode());
    }

    private PaymentProcessorRequest validRequest() {
        CreditCardInfo card = new CreditCardInfo();
        card.setAddress("123 Test Street");
        card.setCardNumber("4111111111111111");
        card.setExpiryDate(expiryDate(2030));
        card.setFirstName("Sat");
        card.setLastname("Mee");
        card.setSecCode("123");

        PaymentProcessorRequest request = new PaymentProcessorRequest();
        request.setCreditCardInfo(card);
        request.setAmount(1000.90);
        return request;
    }

    private Date expiryDate(int year) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(Calendar.YEAR, year);
        calendar.set(Calendar.MONTH, Calendar.DECEMBER);
        calendar.set(Calendar.DAY_OF_MONTH, 31);
        calendar.set(Calendar.HOUR_OF_DAY, 23);
        calendar.set(Calendar.MINUTE, 59);
        calendar.set(Calendar.SECOND, 59);
        calendar.set(Calendar.MILLISECOND, 0);
        return calendar.getTime();
    }
}
