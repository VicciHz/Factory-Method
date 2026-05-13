package se.bytebase.creators;

import se.bytebase.transports.Ship;
import se.bytebase.transports.Transport;

public class SeaLogistics extends Logistics {
  @Override
  public Transport createTransport() {
    return new Ship();
  }
}
