package com.campushub.patterns.creational.factorymethod;

public class ConferenceProgram implements EventProduct {
    @Override
    public String track() {
        return "Talks and panels";
    }
}
