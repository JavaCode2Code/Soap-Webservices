package com.scjp.soap.amz;

import com.scjp.soap.dto.CreditCardInfo;
import com.scjp.soap.dto.PaymentProcessorRequest;
import com.scjp.soap.dto.PaymentProcessorResponse;
import com.scjp.soap.exception.PaymentProcessorException;

import java.util.Date;

public class PaymentProcessorImpl implements PaymentProcessor{
    @Override
    public PaymentProcessorResponse processPayment(PaymentProcessorRequest request)
            throws PaymentProcessorException {
        if (request == null) {
            throw fault("REQUEST_REQUIRED", "Payment request is required.");
        }
        if (request.getAmount() == null || !Double.isFinite(request.getAmount()) || request.getAmount() <= 0) {
            throw fault("INVALID_AMOUNT", "Payment amount must be a finite number greater than zero.");
        }

        CreditCardInfo card = request.getCreditCardInfo();
        if (card == null) {
            throw fault("CARD_INFO_REQUIRED", "Credit card information is required.");
        }
        if (isBlank(card.getCardNumber())) {
            throw fault("CARD_NUMBER_REQUIRED", "Card number is required.");
        }

        String cardNumber = card.getCardNumber().replaceAll("[\\s-]", "");
        if (!cardNumber.matches("\\d{12,19}")) {
            throw fault("INVALID_CARD_NUMBER", "Card number must contain 12 to 19 digits.");
        }
        if (card.getExpiryDate() == null) {
            throw fault("EXPIRY_DATE_REQUIRED", "Card expiry date is required.");
        }
        if (card.getExpiryDate().before(new Date())) {
            throw fault("CARD_EXPIRED", "Card expiry date must not be in the past.");
        }
        if (isBlank(card.getFirstName())) {
            throw fault("FIRST_NAME_REQUIRED", "Card holder first name is required.");
        }
        if (isBlank(card.getLastname())) {
            throw fault("LAST_NAME_REQUIRED", "Card holder last name is required.");
        }
        if (isBlank(card.getSecCode()) || !card.getSecCode().matches("\\d{3,4}")) {
            throw fault("INVALID_SECURITY_CODE", "Security code must contain 3 or 4 digits.");
        }

        PaymentProcessorResponse paymentProcessorResponse = new PaymentProcessorResponse();
        // Business Logic or a call to a Business Logic Class Goes Here.
        paymentProcessorResponse.setResult(true);
        return paymentProcessorResponse;
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    private PaymentProcessorException fault(String code, String message) {
        return new PaymentProcessorException(code, message);
    }
}