import edu.itba.class3.call.cost.CallCostCalculatorService;
import edu.itba.class3.call.costcalculator.implementations.InternationalCallCostCalculator;
import edu.itba.class3.call.costcalculator.implementations.LocalCallCostCalculator;
import edu.itba.class3.call.costcalculator.implementations.NationalCallCostCalculator;
import edu.itba.class3.call.model.Call;
import edu.itba.class3.call.model.PhoneNumber;

import java.util.List;

import static java.lang.System.*;

public class Main {
  public static void main(String[] args) {
    final var localCostCalculator = new LocalCallCostCalculator();
    final var nationalCostCalculator = new NationalCallCostCalculator();
    final var internationalCostCalculator = new InternationalCallCostCalculator();

    final var callCostCalculatorService = new CallCostCalculatorService(List.of(localCostCalculator, nationalCostCalculator, internationalCostCalculator));
    final var localOrigin = PhoneNumber.builder().countryCode(54).areaCode(11).number(388477183).build();
    final var localDestination = PhoneNumber.builder().countryCode(54).areaCode(11).number(373213).build();
    
    final var localCall = Call.builder().origin(localOrigin).destination(localDestination)
        .callCostCalculatorService(callCostCalculatorService).build();
    
    out.println("The cost for a local call is: USD " + localCall.calculateCost());    
  }
}
  