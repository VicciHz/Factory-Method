package se.bytebase.creators;

import se.bytebase.transports.Transport;

public abstract class Logistics {
  // Fabriksmetoden — underklassen bestämmer vad som skapas
  public abstract Transport createTransport();

  // Affärslogiken använder produkten via gränssnittet
  public void planDelivery(String origin, String destination) {
    Transport transport = createTransport();
    System.out.println("Planerar leverans...");
    transport.deliver(origin, destination);
  }
}
