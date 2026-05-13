package se.bytebase.transports;

public interface Transport {
  void deliver(String origin, String destination);
}
