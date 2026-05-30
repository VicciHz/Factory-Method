package se.bytebase;

import se.bytebase.transports.Airplane;
import se.bytebase.transports.Ship;
import se.bytebase.transports.Transport;
import se.bytebase.transports.Truck;

// TODO: Transport is chosen with an if-statement and new.
// Create an abstract Logistics class with a factory method createTransport().
// Let subclasses (RoadLogistics, SeaLogistics, AirLogistics) decide
// which transport to create. Main should only talk to Logistics.
// BONUS: Add your own "Logistics" Type and use it in the code.
public class Main {
  public static void main(String[] args) {
    Transport transport;
    String mode = "sea";

    if (mode.equals("road")) {
      transport = new Truck();
    } else if (mode.equals("sea")) {
      transport = new Ship();
    } else {
      transport = new Airplane();
    }

    String origin = "Stockholm";
    String destination = "Oslo";
    System.out.println("Planerar leverans...");
    transport.deliver(origin, destination);
  }
}
