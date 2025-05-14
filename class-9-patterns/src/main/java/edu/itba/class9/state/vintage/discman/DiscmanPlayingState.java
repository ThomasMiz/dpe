package edu.itba.class9.state.vintage.discman;

import java.awt.*;

public class DiscmanPlayingState implements DiscmanState {
    public static final DiscmanPlayingState INSTANCE = new DiscmanPlayingState();

    private DiscmanPlayingState() {}

    @Override
    public String status() {
        return "Playing";
    }

    @Override
    public void playPressed(DiscmanContext context) {
        context.setState(DiscmanPausedState.INSTANCE);
        context.setColor(Color.YELLOW);
    }

    @Override
    public void stopPressed(DiscmanContext context) {
        context.setState(DiscmanStoppedState.INSTANCE);
        context.setColor(Color.RED);
    }

    @Override
    public String toString() {
        return "Playing like crazy yo";
    }
}
