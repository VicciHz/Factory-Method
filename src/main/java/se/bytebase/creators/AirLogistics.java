package se.bytebase.creators;

import se.bytebase.transports.Airplane;
import se.bytebase.transports.Transport;

public class AirLogistics extends Logistics {
  @Override
  public Transport createTransport() {
    return new Airplane();
  }
}
