package edu.itba.class9.state.vintage.discman;

public class Discman {
    private final DiscmanContext context = new DiscmanContext();

    public void playPressed() {
        this.context.playPressed();
    }

    public void stopPressed() {
        this.context.stopPressed();
    }

    public String status() {
        return this.context.status();
    }
}
