package se.bytebase;

import se.bytebase.transports.Airplane;
import se.bytebase.transports.Ship;
import se.bytebase.transports.Transport;
import se.bytebase.transports.Truck;

// Goal: Refactor to use the Factory Method pattern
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
