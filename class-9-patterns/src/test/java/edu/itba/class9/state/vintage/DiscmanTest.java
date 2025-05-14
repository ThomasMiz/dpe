package edu.itba.class9.state.vintage;

import edu.itba.class9.state.vintage.discman.Discman;
import org.junit.jupiter.api.Test;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;

class DiscmanTest {

    @Test
    void testDiscmanIsStoppedWhenCreated() {
        final var discman = new Discman();
        assertThat(discman.status(), is("Stopped"));
    }

    @Test
    void testDiscmanIsPlayingWhenPlayPressed() {
        final var discman = new Discman();
        discman.playPressed();
        assertThat(discman.status(), is("Playing"));
    }

    @Test
    void testDiscmanIsPausedWhenPlayPressed() {
        final var discman = new Discman();
        discman.playPressed();
        discman.playPressed();
        assertThat(discman.status(), is("Paused"));
    }

    @Test
    void testDiscmanIsStoppedWhenPlayingAndStopPressed() {
        final var discman = new Discman();
        discman.playPressed();
        discman.stopPressed();
        assertThat(discman.status(), is("Stopped"));
    }
}
