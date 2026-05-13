package se.bytebase.transports;

public class Airplane implements Transport {
  @Override
  public void deliver(String origin, String destination) {
    System.out.println("✈️  Flygplan levererar: " + origin + " → " + destination + " (direktflyg)");
  }

}
