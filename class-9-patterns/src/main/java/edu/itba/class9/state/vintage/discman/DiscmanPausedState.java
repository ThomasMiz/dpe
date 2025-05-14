package edu.itba.class9.state.vintage.discman;

import java.awt.*;

public class DiscmanPausedState implements DiscmanState {
    public static final DiscmanPausedState INSTANCE = new DiscmanPausedState();

    private DiscmanPausedState() {}

    @Override
    public String status() {
        return "Paused";
    }

    @Override
    public void playPressed(DiscmanContext context) {
        context.setState(DiscmanPlayingState.INSTANCE);
        context.setColor(Color.GREEN);
    }

    @Override
    public void stopPressed(DiscmanContext context) {
        context.setState(DiscmanStoppedState.INSTANCE);
        context.setColor(Color.RED);
    }

    @Override
    public String toString() {
        return "Super paused";
    }
}
