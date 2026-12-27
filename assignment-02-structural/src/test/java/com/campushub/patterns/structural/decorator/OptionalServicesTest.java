package com.campushub.patterns.structural.decorator;

import com.campushub.domain.AddOn;
import com.campushub.dto.BookingContracts.PriceLine;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.Set;
import static org.assertj.core.api.Assertions.assertThat;

class OptionalServicesTest {
    private static final BigDecimal BASE = new BigDecimal("40.00");
    private final OptionalServices services = new OptionalServices();

    @Test
    void emptySelectionKeepsBasePrice() {
        var price = services.price(BASE, Set.of());

        assertThat(price.total()).isEqualTo(new BigDecimal("40.00"));
        assertThat(price.addons()).isEmpty();
    }

    @Test
    void addsOnlySelectedServices() {
        var price = services.price(BASE, Set.of(AddOn.CERTIFICATE, AddOn.MATERIALS));

        assertThat(price.total()).isEqualTo(new BigDecimal("48.00"));
        assertThat(price.addons()).extracting(PriceLine::description)
                .containsExactly("Certificate", "Printed materials");
    }

    @Test
    void stacksAllServicesInFixedOrder() {
        var price = services.price(BASE, Set.of(AddOn.MATERIALS, AddOn.CATERING, AddOn.CERTIFICATE));

        assertThat(price.total()).isEqualTo(new BigDecimal("58.00"));
        assertThat(price.addons()).extracting(PriceLine::description)
                .containsExactly("Certificate", "Catering", "Printed materials");
    }
}