package com.campushub.patterns.creational.abstractfactory;

import com.campushub.domain.EventFormat;
import com.campushub.domain.ResourceFamily;
import org.springframework.stereotype.Component;

@Component
public class OnlineResourceFactory implements ResourceFactory {

    @Override
    public EventFormat format() {
        return EventFormat.ONLINE;
    }

    @Override
    public ResourceFamily.Venue createVenue() {
        return new ResourceFamily.Venue(format(), "Virtual meeting room");
    }

    @Override
    public ResourceFamily.Attendance createAttendance() {
        return new ResourceFamily.Attendance(format(), "Online check-in");
    }

    @Override
    public ResourceFamily.Materials createMaterials() {
        return new ResourceFamily.Materials(format(), "Digital materials");
    }
}
