package com.campushub.patterns.structural.decorator;

import com.campushub.domain.AddOn;
import com.campushub.dto.BookingContracts;
import com.campushub.dto.BookingContracts.PriceLine;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

abstract class BookingPriceDecorator implements BookingPrice {

    private final BookingPrice wrapped;
    private final PriceLine line;

    protected BookingPriceDecorator(BookingPrice wrapped, AddOn addOn, BigDecimal amount) {
        this.wrapped = wrapped;
        this.line = new PriceLine(addOn.label(), amount);
    }

    @Override
    public BigDecimal total() {
        return wrapped.total().add(line.amount());
    }

    @Override
    public List<BookingContracts.PriceLine> addons() {
        var lines = new ArrayList<>(wrapped.addons());
        lines.add(line);
        return List.copyOf(lines);
    }
}
