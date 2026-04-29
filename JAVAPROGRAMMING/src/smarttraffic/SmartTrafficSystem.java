package smarttraffic;

import java.util.*;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.*;

public class SmartTrafficSystem {

    public static class VehicleEvent {
        public String vehicleId;
        public double speed;
        public String zone;
        public boolean isEmergencyVehicle;
        public long timestamp;

        public VehicleEvent(String vehicleId, double speed, String zone,
                            boolean isEmergencyVehicle, long timestamp) {
            this.vehicleId = vehicleId;
            this.speed = speed;
            this.zone = zone;
            this.isEmergencyVehicle = isEmergencyVehicle;
            this.timestamp = timestamp;
        }
    }

    public static class ViolationRecord {
        public String vehicleId;
        public double speed;
        public String zone;
        public int fine;

        public ViolationRecord(String vehicleId, double speed, String zone, int fine) {
            this.vehicleId = vehicleId;
            this.speed = speed;
            this.zone = zone;
            this.fine = fine;
        }

        @Override
        public String toString() {
            return "Vehicle : " + vehicleId + " | Speed : " + speed +
                    " | Zone : " + zone + " | Fine : ₹" + fine;
        }
    }

    public static class TrafficRules {
        public static Predicate<VehicleEvent> violationFilter =
                event -> event.speed > 80 && !event.isEmergencyVehicle;

        public static Function<Double, Integer> fineCalculator = speed -> {
            if (speed > 120) return 5000;
            else if (speed > 100) return 3000;
            else return 1000;
        };
    }

    public static List<ViolationRecord> processViolations(List<VehicleEvent> events) {
        return events
                .parallelStream()
                .filter(Objects::nonNull)
                .filter(e -> e.zone != null && !e.zone.isEmpty())
                .filter(TrafficRules.violationFilter)
                .map(event -> {
                    String vehicleId = Optional.ofNullable(event.vehicleId).orElse("Unknown");
                    String zone      = Optional.ofNullable(event.zone).orElse("Unknown_Zone");
                    int fine         = TrafficRules.fineCalculator.apply(event.speed);
                    return new ViolationRecord(vehicleId, event.speed, zone, fine);
                })
                .collect(Collectors.toList());
    }

    public static void main(String[] args) {

        List<VehicleEvent> events = Arrays.asList(
                new VehicleEvent("MH12AB1234", 95,  "pune-west", false, System.currentTimeMillis()),
                new VehicleEvent("MH14XY3456", 130, "pune-east", false, System.currentTimeMillis()),
                new VehicleEvent("MH12AB1234", 110, "Mumbai",    false, System.currentTimeMillis()),
                new VehicleEvent("MH12AB1234", 70,  null,        false, System.currentTimeMillis()),
                new VehicleEvent("MH12AB1234", 140, "pune-west", true,  System.currentTimeMillis())
        );

        List<ViolationRecord> violations = processViolations(events);

        Consumer<ViolationRecord> logger = System.out::println;

        System.out.println("===== Traffic Violations =====");
        violations.forEach(logger);

        int totalFine = violations.stream()
                .map(v -> v.fine)
                .reduce(0, Integer::sum);

        long totalViolations = violations.stream().count();

        Map<String, Long> violationsByZone = violations.stream()
                .collect(Collectors.groupingBy(v -> v.zone, Collectors.counting()));

        System.out.println("\n===== Summary =====");
        System.out.println("Total Violations : " + totalViolations);
        System.out.println("Total Fines      : ₹" + totalFine);

        System.out.println("\n===== Violations By Zone =====");
        violationsByZone.forEach((zone, count) ->
                System.out.println("Zone : " + zone + " | Count : " + count));
    }
}