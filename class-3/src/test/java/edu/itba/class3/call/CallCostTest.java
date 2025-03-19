package edu.itba.class3.call;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;

import java.util.List;

import edu.itba.class3.call.costcalculator.InternationalCallCostCalculator;
import edu.itba.class3.call.costcalculator.LocalCallCostCalculator;
import edu.itba.class3.call.costcalculator.NationalCallCostCalculator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CallCostTest {
	private Call localCall;
	private Call nationalCall;
	private Call internationalCall;

	@BeforeEach
	void setUp() {
		final var localOrigin = PhoneNumber.builder().countryCode(54).areaCode(11).number(388477183).build();
		final var localDestination = PhoneNumber.builder().countryCode(54).areaCode(11).number(373213).build();
		final var nationalDestination = PhoneNumber.builder().countryCode(54).areaCode(351).number(49963523).build();
		final var internationalDestination = PhoneNumber.builder().countryCode(39).areaCode(73).number(97766354)
				.build();

		final var callCostCalculatorService = new CallCostCalculatorService(List.of(new LocalCallCostCalculator(),
				new NationalCallCostCalculator(), new InternationalCallCostCalculator()));

		this.localCall = Call.builder().origin(localOrigin).destination(localDestination)
				.callCostCalculatorService(callCostCalculatorService).build();
		this.nationalCall = Call.builder().origin(localOrigin).destination(nationalDestination)
				.callCostCalculatorService(callCostCalculatorService).build();
		this.internationalCall = Call.builder().origin(localOrigin).destination(internationalDestination)
				.callCostCalculatorService(callCostCalculatorService).build();
	}

	@Test
	void calculateCostOfLocalCall() {
		final double localCost = this.localCall.calculateCost();
		assertThat(localCost, is(0.2));
	}
	@Test
	void calculateCostOfNationalCall() {
		final double nationalCost = this.nationalCall.calculateCost();
		assertThat(nationalCost, is(0.5));
	}

	@Test
	void calculateCostOfInternationalCall() {
		final double internationalCost = this.internationalCall.calculateCost();
		assertThat(internationalCost, is(1.0));
	}

	@Test
	void isLocalReturnsTrueWhenCallIsLocal() {
		assertThat(this.localCall.isLocal(), is(true));
	}

	@Test
	void isLocalReturnsFalseWhenCallIsNational() {
		assertThat(this.nationalCall.isLocal(), is(false));
	}

	@Test
	void isLocalReturnsFalseWhenCallIsInternational() {
		assertThat(this.internationalCall.isLocal(), is(false));
	}

	@Test
	void isNationalReturnsTrueWhenCallIsNational() {
		assertThat(this.nationalCall.isNational(), is(true));
	}

	@Test
	void isInternationalReturnsTrueWhenCallIsInternational() {
		assertThat(this.internationalCall.isInternational(), is(true));
	}

}
