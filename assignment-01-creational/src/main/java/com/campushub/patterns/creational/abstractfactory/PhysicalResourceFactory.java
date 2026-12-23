package com.campushub.patterns.creational.abstractfactory;
import com.campushub.domain.EventFormat;
import com.campushub.domain.ResourceFamily;
import org.springframework.stereotype.Component;

@Component
public class PhysicalResourceFactory implements ResourceFactory {

    @Override
    public EventFormat format() {
        return EventFormat.PHYSICAL;
    }

    @Override
    public ResourceFamily.Venue createVenue() {
        return new ResourceFamily.Venue(format(), "Campus room");
    }

    @Override
    public ResourceFamily.Attendance createAttendance() {
        return new ResourceFamily.Attendance(format(), "On-site check-in desk");
    }

    @Override
    public ResourceFamily.Materials createMaterials() {
        return new ResourceFamily.Materials(format(), "Printed welcome pack");
    }
}
