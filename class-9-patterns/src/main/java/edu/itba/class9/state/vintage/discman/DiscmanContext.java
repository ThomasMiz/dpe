package edu.itba.class9.state.vintage.discman;

import lombok.Data;

import java.awt.*;

@Data
class DiscmanContext {
    private DiscmanState state = DiscmanStoppedState.INSTANCE;
    private Color color = Color.RED;

    public void playPressed() {
        this.state.playPressed(this);
    }

    public void stopPressed() {
        this.state.stopPressed(this);
    }

    public String status() {
        return this.state.status();
    }
}
