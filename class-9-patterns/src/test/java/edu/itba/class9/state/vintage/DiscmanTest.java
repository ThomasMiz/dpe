package edu.itba.class9.state.vintage;

import static org.hamcrest.MatcherAssert.assertThat;

import org.junit.jupiter.api.Test;

class DiscmanTest {

  @Test
  void testDiscmanIsStoppedWhenCreated() {
    final var discman = new Discman();
    assertThat(discman.status(), "Stopped");
  }

  @Test
  void testDiscmanIsPlayingWhenPlayPressed() {
    //    final var discman = new Discman();
    //    discman.playPressed();
    //    assertThat(discman.status(), "Playing");
  }

  @Test
  void testDiscmanIsStoppedWhenPlayingAndStopPressed() {
    //    final var discman = new Discman();
    //    discman.playPressed();
    //    discman.stoppedPressed();
    //		assertThat(discman.status(), "Stopped");
  }
}
