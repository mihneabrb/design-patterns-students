package com.campushub.patterns.creational.prototype;

import com.campushub.domain.Event;
import com.campushub.domain.EventConfig;
import com.campushub.domain.EventFormat;
import com.campushub.domain.EventType;
import com.campushub.patterns.creational.abstractfactory.PhysicalResourceFactory;
import com.campushub.repository.EventRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest

public class EventPrototypeTest {
    private final Event original = new Event(
            new EventConfig(EventType.CONFERENCE, EventFormat.PHYSICAL, "Polifest Open Gates", "Decan",
                    LocalDateTime.of(2027, 9, 10, 12, 0), 300, new BigDecimal("2.00"), "A1 Building", "Open Gates for curious future students",
                    List.of("Talks")),
            "Talks and panels", new PhysicalResourceFactory().createFamily());
    @Autowired
    EventRepository events;

    @Test
    void copyKeepsConfigurationWithNewTitle() {
        Event copy = original.copyEdition("March talks");

        assertThat(copy.getTitle()).isEqualTo("March talks");
        assertThat(copy.getDescription()).isEqualTo("Open Gates for curious future students");
        assertThat(copy.getTrack()).isEqualTo("Talks and panels");
        assertThat(copy.getBasePrice()).isEqualTo(new BigDecimal("2.00"));
        assertThat(copy.getLocation()).isEqualTo("A1 Building");
        assertThat(copy.getOrganizer()).isEqualTo("Decan");
    }

    @Test
    void addingTagToCopyLeavesOriginalUnchanged() {
        Event copy = original.copyEdition("March talks");
        copy.addTag("March");

        assertThat(copy.getTags()).containsExactly("Talks", "March");
        assertThat(original.getTags()).containsExactly("Talks");
    }

    @Test
    void savingCopyCreatesANewRow() {
        Event savedOriginal = events.save(original);
        Event copy = events.save(savedOriginal.copyEdition("March talks"));
        assertThat(copy.getId()).isNotEqualTo(original.getId());
    }
}
