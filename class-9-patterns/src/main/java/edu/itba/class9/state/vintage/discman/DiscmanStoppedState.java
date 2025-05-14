package edu.itba.class9.state.vintage.discman;

import java.awt.*;

public class DiscmanStoppedState implements DiscmanState {
    public static final DiscmanStoppedState INSTANCE = new DiscmanStoppedState();

    private DiscmanStoppedState() {}

    @Override
    public String status() {
        return "Stopped";
    }

    @Override
    public void playPressed(DiscmanContext context) {
        context.setState(DiscmanPlayingState.INSTANCE);
        context.setColor(Color.GREEN);
    }

    @Override
    public void stopPressed(DiscmanContext context) {

    }

    @Override
    public String toString() {
        return "Stopped AF boi";
    }
}
