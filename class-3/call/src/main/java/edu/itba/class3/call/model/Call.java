package edu.itba.class3.call.model;

import edu.itba.class3.call.cost.CallCostCalculatorService;
import lombok.Builder;

@Builder
public class Call {
  private final PhoneNumber origin;
  private final PhoneNumber destination;
  private final CallCostCalculatorService callCostCalculatorService;

  public double calculateCost() {
    return this.callCostCalculatorService.calculateCost(this);
  }

  public boolean isLocal() {
    return this.origin.isSameCountryAs(this.destination) && this.origin.isSameAreaAs(this.destination);
  }

  public boolean isNational() {
    return this.origin.isSameCountryAs(this.destination) && !this.origin.isSameAreaAs(this.destination);
  }

  public boolean isInternational() {
    return !this.isLocal() && !this.isNational();
  }

}
