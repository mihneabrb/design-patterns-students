package com.campushub.patterns.structural.decorator;

import com.campushub.domain.AddOn;

import java.math.BigDecimal;

public class CateringDecorator extends BookingPriceDecorator {
    private static final BigDecimal PRICE = new BigDecimal("10.00");

    CateringDecorator(BookingPrice wrapped) {
        super(wrapped, AddOn.CATERING, PRICE);
    }
}
