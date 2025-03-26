package edu.itba.class3.call;

import edu.itba.class3.call.cost.CallCostCalculator;
import edu.itba.class3.call.cost.CallCostCalculatorService;
import edu.itba.class3.call.exception.CallCostCalculatorNotFound;
import edu.itba.class3.call.model.Call;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CallCostCalculatorServiceTest {
  @Mock
  private Call aCall;
  @Mock
  private CallCostCalculator localCallCostCalculator;
  @Mock
  private CallCostCalculator nationalCallCostCalculator;
  @Mock
  private CallCostCalculator internationalCallCostCalculator;
  
  @Test
  void calculateCostServiceReturnsValueWhenMultipleCalculators() {
    final var callCostCalculatorService = new CallCostCalculatorService(List.of(localCallCostCalculator,
        nationalCallCostCalculator, internationalCallCostCalculator));
    
    when(localCallCostCalculator.appliesTo(any())).thenReturn(true);
    when(localCallCostCalculator.calculateCost(any())).thenReturn(0.2);
    
    final var localCost = callCostCalculatorService.calculateCost(aCall);
    assertThat(localCost, is(0.2));
  }

  @Test
  void calculateCostServiceThrowsNoCallCostCalculatorWhenNoneProvided() {
    final var callCostCalculatorService = new CallCostCalculatorService(List.of());
    assertThrows(CallCostCalculatorNotFound.class, () -> callCostCalculatorService.calculateCost(aCall));    
  }

}
