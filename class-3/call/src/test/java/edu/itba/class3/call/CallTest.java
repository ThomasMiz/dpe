package edu.itba.class3.call;

import edu.itba.class3.call.cost.CallCostCalculatorService;
import edu.itba.class3.call.model.Call;
import edu.itba.class3.call.model.PhoneNumber;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CallTest {
  private Call localCall;
  private Call nationalCall;
  private Call internationalCall;

  @Mock
  private CallCostCalculatorService callCostCalculatorService;

  @BeforeEach
  void setUp() {
    final var localOrigin = PhoneNumber.builder().countryCode(54).areaCode(11).number(388477183).build();
    final var localDestination = PhoneNumber.builder().countryCode(54).areaCode(11).number(373213).build();
    final var nationalDestination = PhoneNumber.builder().countryCode(54).areaCode(351).number(49963523).build();
    final var internationalDestination = PhoneNumber.builder().countryCode(39).areaCode(73).number(97766354)
        .build();

    this.localCall = Call.builder().origin(localOrigin).destination(localDestination)
        .callCostCalculatorService(callCostCalculatorService).build();
    this.nationalCall = Call.builder().origin(localOrigin).destination(nationalDestination)
        .callCostCalculatorService(callCostCalculatorService).build();
    this.internationalCall = Call.builder().origin(localOrigin).destination(internationalDestination)
        .callCostCalculatorService(callCostCalculatorService).build();
  }

  @Test
  void calculateCostOfACall() {
    when(callCostCalculatorService.calculateCost(any())).thenReturn(1.0);

    final double localCost = this.localCall.calculateCost();
    assertThat(localCost, is(1.0));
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
