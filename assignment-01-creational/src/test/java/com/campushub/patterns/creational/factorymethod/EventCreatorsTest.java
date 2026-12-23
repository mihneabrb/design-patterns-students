package com.campushub.patterns.creational.factorymethod;

import com.campushub.domain.EventType;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.assertj.core.api.Assertions.assertThat;

class EventCreatorsTest {

    @Test
    void workshopCreatorGivesHandsOnLabTrack() {
        EventCreator creator = new WorkshopCreator();
        assertThat(creator.previewTrack()).isEqualTo("Hands-on lab");
    }

    @Test
    void conferenceCreatorGivesTalksAndPanelsTrack() {
        EventCreator creator = new ConferenceCreator();
        assertThat(creator.previewTrack()).isEqualTo("Talks and panels");
    }

    @Test
    void hackathonCreatorGivesTeamChallengeTrack() {
        EventCreator creator = new HackathonCreator();
        assertThat(creator.previewTrack()).isEqualTo("Team challenge");
    }

    @Test
    void registryFindsCreatorByType() {
        var creators = new EventCreators(
                List.of(new WorkshopCreator(), new ConferenceCreator(), new HackathonCreator()));
        assertThat(creators.require(EventType.CONFERENCE)).isInstanceOf(ConferenceCreator.class);
    }
}