package com.campushub.patterns.creational.builder;

import com.campushub.domain.EventFormat;
import com.campushub.domain.EventType;
import com.campushub.exception.CampusException;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class EventBuilderTest {
    private static final LocalDateTime START = LocalDateTime.of(2045, 7, 11, 8, 30);

    @Test
    void fillsDefaultsWhenOptionalValuesAreMissing() {
        var config = new EventBuilder(EventType.WORKSHOP, EventFormat.ONLINE, "Title", "Students", START, 30).build();

        assertThat(config.basePrice()).isEqualTo(new BigDecimal("0.00"));
        assertThat(config.location()).isEqualTo("Virtual campus");
        assertThat(config.tags()).isEmpty();
    }

    @Test
    void rejectsZeroCapacity() {
        var builder = new EventBuilder(EventType.WORKSHOP, EventFormat.ONLINE, "Title", "Students", START, 0);
        assertThatThrownBy(builder::build).isInstanceOf(CampusException.class);
    }

    @Test
    void laterChangesToTagListDoNotAffectBuilder() {
        var tags = new ArrayList<>(List.of("Java"));
        var builder = new EventBuilder(EventType.WORKSHOP, EventFormat.ONLINE, "Title", "Students", START, 30)
                .tags(tags);
        tags.add("Late");

        assertThat(builder.build().tags()).containsExactly("Java");
    }
}