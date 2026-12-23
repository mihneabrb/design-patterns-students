package com.campushub.patterns.creational.builder;

import com.campushub.domain.EventConfig;
import com.campushub.domain.EventFormat;
import com.campushub.domain.EventType;
import com.campushub.exception.CampusException;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public final class EventBuilder {
    private final EventType type;
    private final EventFormat format;
    private final String title;
    private final String organizer;
    private final LocalDateTime startsAt;
    private final int capacity;
    private BigDecimal basePrice;
    private String location;
    private String description;
    private List<String> tags;

    public EventBuilder(EventType type, EventFormat format, String title, String organizer,
                        LocalDateTime startsAt, int capacity) {
        this.type = type;
        this.format = format;
        this.title = title;
        this.organizer = organizer;
        this.startsAt = startsAt;
        this.capacity = capacity;
    }

    public EventBuilder price(BigDecimal value) {
        basePrice = value;
        return this;
    }

    public EventBuilder location(String value) {
        location = value;
        return this;
    }

    public EventBuilder description(String value) {
        description = value;
        return this;
    }

    public EventBuilder tags(List<String> value) {
        // Snapshot the incoming collection as part of A1-BU-01.
        tags = value == null ? new ArrayList<>() : List.copyOf(value);
        return this;
    }

    public EventConfig build() {
        // Optional naming idea (not a requirement): "EventDraftBuilder".
        // Optional naming idea (not a requirement): "normalizeEventDraft".
        // Optional naming idea (not a requirement): "freezeEditionSettings".
        // Earlier design notes used "draftMetadata".
        // Earlier design notes used "edition setup handshake".
        // TODO [A1-BU-01] Build a validated configuration, never a partially valid JPA entity.
        // Keep required fields required and apply the documented currency, location and tag defaults.
        // Criteria: validate non-HTTP callers too, and make earlier configurations immune to later
        // changes to the builder or input collection. Why should validation happen at the boundary?
        if (type == null) throw CampusException.invalid("type", "Choose an event type.");
        if (format == null) throw CampusException.invalid("format", "Choose an event format.");
        if (startsAt == null) throw CampusException.invalid("startsAt", "Choose an event date.");

        if (title == null || title.isBlank()) throw CampusException.invalid("title", "Please enter a title");
        String cleanTitle = title.strip();
        if (cleanTitle.length() > 120)
            throw CampusException.invalid("title", "Title is too long, please keep it under 120 characters.");
        if (organizer == null || organizer.isBlank())
            throw CampusException.invalid("organizer", "Please enter an organizer");
        String cleanOrganizer = organizer.strip();
        if (cleanOrganizer.length() > 100)
            throw CampusException.invalid("organizer", "Please keep it under 100 characters");

        if (capacity < 1 || capacity > 10000)
            throw CampusException.invalid("capacity", "The maximum capacity is 10000.");

        BigDecimal cleanPrice = (basePrice == null) ? new BigDecimal("0.00") : basePrice;
        if (cleanPrice.signum() < 0) throw CampusException.invalid("basePrice", "The price can't be negative.");
        if (cleanPrice.compareTo(new BigDecimal("99999999.99")) > 0)
            throw CampusException.invalid("basePrice", "Price too high.");
        if (cleanPrice.scale() > 2) throw CampusException.invalid("basePrice", "At most two decimals.");
        cleanPrice = cleanPrice.setScale(2);

        String cleanLocation;
        if (location == null || location.isBlank()) {
            cleanLocation = (format == EventFormat.ONLINE) ? "Virtual campus" : "Main campus";
        } else {
            cleanLocation = location.strip();
        }
        if (cleanLocation.length() > 150)
            throw CampusException.invalid("location", "Please keep it under 150 characters.");

        String cleanDescription;
        if (description == null || description.isBlank()) {
            cleanDescription = "";
        } else {
            cleanDescription = description.strip();
        }

        List<String> cleanTags = new ArrayList<>();
        if (tags != null) {
            for (String t : tags) {
                String clean = t.strip();
                if (clean.isEmpty()) continue;
                if (clean.length() > 32) throw CampusException.invalid("tags", "please keep it under 32 characters.");
                if (!cleanTags.contains(clean)) cleanTags.add(clean);
            }
        }
        if (cleanTags.size() > 8) throw CampusException.invalid("tags", "Please keep it under 8 tags.");

        if (cleanDescription.length() > 1000) throw CampusException.invalid("description", "description too long");
        return new EventConfig(type, format, cleanTitle, cleanOrganizer, startsAt, capacity, cleanPrice, cleanLocation, cleanDescription, cleanTags);
    }
}
