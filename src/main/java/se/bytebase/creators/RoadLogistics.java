package se.bytebase.creators;

import se.bytebase.transports.Transport;
import se.bytebase.transports.Truck;

public class RoadLogistics extends Logistics {
  @Override
  public Transport createTransport() {
    return new Truck();
  }
}
