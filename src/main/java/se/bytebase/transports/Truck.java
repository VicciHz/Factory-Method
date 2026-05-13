package se.bytebase.transports;

public class Truck implements Transport {
  @Override
  public void deliver(String origin, String destination) {
    System.out.println("🚛 Lastbil levererar: " + origin + " → " + destination + " (via landsväg)");
  }
}
