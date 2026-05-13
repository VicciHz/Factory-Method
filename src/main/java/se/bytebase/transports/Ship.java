package se.bytebase.transports;

public class Ship implements Transport {
  @Override
  public void deliver(String origin, String destination) {
    System.out.println("🚢 Fartyg levererar: " + origin + " → " + destination + " (via havsrutt)");
  }
}
