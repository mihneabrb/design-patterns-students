package com.campushub.patterns.creational.factorymethod;

public class HackathonProgram implements EventProduct {
    @Override
    public String track() {
        return "Team challenge";
    }
}
