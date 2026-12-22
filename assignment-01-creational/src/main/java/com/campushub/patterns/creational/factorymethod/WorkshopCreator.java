package com.campushub.patterns.creational.factorymethod;

import com.campushub.domain.EventType;
import org.springframework.stereotype.Component;

@Component
public class WorkshopCreator extends EventCreator {
    @Override
    public EventType type() {
        return EventType.WORKSHOP;
    }

    @Override
    protected EventProduct createProduct() {
        return new WorkshopProgram();
    }
}
