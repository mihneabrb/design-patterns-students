package com.campushub.patterns.structural.decorator;

import com.campushub.domain.AddOn;

import java.math.BigDecimal;

public class MaterialsDecorator extends BookingPriceDecorator {
    private static final BigDecimal PRICE = new BigDecimal("3.00");

    MaterialsDecorator(BookingPrice wrapped) {
        super(wrapped, AddOn.MATERIALS, PRICE);
    }
}
