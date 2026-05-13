package se.bytebase;

import se.bytebase.creators.AirLogistics;
import se.bytebase.creators.Logistics;
import se.bytebase.creators.RoadLogistics;
import se.bytebase.creators.SeaLogistics;

public class Main {
  public static void main(String[] args) {
    // Klienten väljer Creator — inte konkret produkt
    Logistics logistics;

    String mode = "sea"; // Kan komma från config eller användarval

    if (mode.equals("road")) {
      logistics = new RoadLogistics();
    } else if (mode.equals("sea")) {
      logistics = new SeaLogistics();
    } else {
      logistics = new AirLogistics();
    }

    // Klientkoden behöver inte ändras när nya transporttyper läggs till
    logistics.planDelivery("Stockholm", "Oslo");
  }
}
