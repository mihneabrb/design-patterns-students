package com.campushub.patterns.creational.factorymethod;

import com.campushub.domain.EventType;
import org.springframework.stereotype.Component;

@Component
public class HackathonCreator extends EventCreator  {
    @Override
    public EventType type() {
        return EventType.HACKATHON;
    }

    @Override
    protected EventProduct createProduct() {
        return new HackathonProgram();
    }
}
