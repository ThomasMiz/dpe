package edu.itba.class2.call;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;

class CallCostTest {
    private Call localCall;
    private Call nationalCall;
    private Call internationalCall;

    @BeforeEach
    void setUp() {
        this.localCall = new Call(54, 11, 388477183, 54, 11, 373213);
        this.nationalCall = new Call(54, 11, 388477183, 54, 32344, 4833213);
        this.internationalCall = new Call(54, 11, 388477183, 323, 594, 8232653);
    }

    /**
     * Uncomment tests one by one and implement the code to make them pass
     */

    @Test
    public void calculateCostOfLocalCall() {
        final double localCost = localCall.calculateCost();
        assertThat(localCost, is(0.2));
    }

    @Test
    public void calculateCostOfNationalCall() {
        final double nationalCost = nationalCall.calculateCost();
        assertThat(nationalCost, is(0.5));
    }

    @Test
    public void calculateCostOfInternationalCall() {
        final double internationalCost = internationalCall.calculateCost();
        assertThat(internationalCost, is(1.0));
    }

    /* @Test public void isLocalReturnsTrueWhenCallIsLocal() {
     * assertThat(localCall.isLocal(), is(true)); }
     *
     * @Test public void isLocalReturnsFalseWhenCallIsNational() {
     * assertThat(nationalCall.isLocal(), is(false)); }
     *
     * @Test public void isLocalReturnsFalseWhenCallIsInternational() {
     * assertThat(internationalCall.isLocal(), is(false)); }
     *
     * @Test public void isNationalReturnsTrueWhenCallIsNational() {
     * assertThat(nationalCall.isNational(), is(true)); }
     *
     * @Test public void isInternationalReturnsTrueWhenCallIsInternational() {
     * assertThat(internationalCall.isInternational(), is(true)); }
     *
     */
}
