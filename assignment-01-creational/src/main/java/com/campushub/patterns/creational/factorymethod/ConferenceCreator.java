package com.campushub.patterns.creational.factorymethod;

import com.campushub.domain.EventType;
import org.springframework.stereotype.Component;

@Component
public class ConferenceCreator extends EventCreator {
    @Override
    public EventType type() {
        return EventType.CONFERENCE;
    }

    @Override
    protected EventProduct createProduct() {
        return new ConferenceProgram();
    }
}
