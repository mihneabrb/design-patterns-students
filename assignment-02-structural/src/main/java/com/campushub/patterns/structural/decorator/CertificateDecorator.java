package com.campushub.patterns.structural.decorator;

import com.campushub.domain.AddOn;

import java.math.BigDecimal;

public class CertificateDecorator extends BookingPriceDecorator {
    private static final BigDecimal PRICE = new BigDecimal("5.00");

    protected CertificateDecorator(BookingPrice wrapped) {
        super(wrapped, AddOn.CERTIFICATE, PRICE);
    }
}
