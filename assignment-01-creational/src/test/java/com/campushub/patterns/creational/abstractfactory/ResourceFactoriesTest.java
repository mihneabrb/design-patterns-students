package com.campushub.patterns.creational.abstractfactory;

import com.campushub.domain.EventFormat;
import com.campushub.domain.ResourceFamily;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class ResourceFactoriesTest {

    @Test
    void onlineFactoryGivesOnlineFamily() {
        ResourceFactory factory = new OnlineResourceFactory();

        assertThat(factory.createFamily()).isEqualTo(new ResourceFamily(
                new ResourceFamily.Venue(EventFormat.ONLINE, "Virtual meeting room"),
                new ResourceFamily.Attendance(EventFormat.ONLINE, "Online check-in"),
                new ResourceFamily.Materials(EventFormat.ONLINE, "Digital materials")));
    }

    @Test
    void physicalFactoryGivesPhysicalFamily() {
        ResourceFactory factory = new PhysicalResourceFactory();

        assertThat(factory.createFamily()).isEqualTo(new ResourceFamily(
                new ResourceFamily.Venue(EventFormat.PHYSICAL, "Campus room"),
                new ResourceFamily.Attendance(EventFormat.PHYSICAL, "On-site check-in desk"),
                new ResourceFamily.Materials(EventFormat.PHYSICAL, "Printed welcome pack")));
    }

    @Test
    void registryFindsFamilyByFormat() {
        var factories = new ResourceFactories(List.of(new OnlineResourceFactory(), new PhysicalResourceFactory()));

        assertThat(factories.resourcesFor(EventFormat.ONLINE))
                .isEqualTo(new OnlineResourceFactory().createFamily());
        assertThat(factories.resourcesFor(EventFormat.PHYSICAL))
                .isEqualTo(new PhysicalResourceFactory().createFamily());
    }
}
