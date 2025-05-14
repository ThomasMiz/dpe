package edu.itba.class9.state.vintage.discman;

interface DiscmanState {

    String status();

    void playPressed(DiscmanContext context);

    void stopPressed(DiscmanContext context);
}
