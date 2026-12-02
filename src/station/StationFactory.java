package station;

import cars.Car;
import config.*;
import logging.Logger;
import queues.*;

import java.util.ArrayList;
import java.util.List;

public class StationFactory {

    private final Config config;
    private final Stats stats;
    private final Logger logger;

    public StationFactory(Config config, Stats stats, Logger logger) {
        this.config = config;
        this.stats = stats;
        this.logger = logger;
    }

    public List<CarStation> createStations() {
        List<CarStation> stations = new ArrayList<>();

        for (String key : config.keys()) {
            if (!key.startsWith("station.")) {
                continue;
            }

            String name = key.substring("station.".length());

            if (name.isBlank()) {
                throw new ConfigException("Station name is missing");
            }

            String[] parts = config.get(key).trim().split("\\s+");
// get(key) = value
            if (parts.length != 4) {
                throw new ConfigException(
                        "Invalid station configuration: " + key
                );
            }

            String fuelType = parts[0];
            String diningType = parts[1];
            String queueType = parts[2];

            int capacity;
            try {
                capacity = Integer.parseInt(parts[3]);
            } catch (NumberFormatException e) {
                throw new ConfigException(
                        "Invalid capacity for " + name, e
                );
            }

            Refuelable fuel = createFuel(fuelType);
            Dineable dining = createDining(diningType);
            Queue<Car> queue = createQueue(queueType, capacity);

            stations.add(new CarStation(name, queue, fuel, dining));
        }

        if (stations.isEmpty()) {
            throw new ConfigException("No stations configured");
        }

        return stations;
    }

    private Refuelable createFuel(String type) {
        return switch (type) {
            case "ELECTRIC" -> new ElectricStation(stats, logger);
            case "GAS" -> new GasStation(stats, logger);
            default -> throw new ConfigException(
                    "Unknown fuel type: " + type
            );
        };
    }

    private Dineable createDining(String type) {
        return switch (type) {
            case "PEOPLE" -> new PeopleDinner(stats, logger);
            case "ROBOTS" -> new RobotDinner(stats, logger);
            case "NONE" -> new NoDining();
            default -> throw new ConfigException(
                    "Unknown dining type: " + type
            );
        };
    }

    private Queue<Car> createQueue(String type, int capacity) {

        if (capacity < 0 || (type.equals("circular") && capacity <= 0)) {
            throw new ConfigException("Invalid queue capacity");
        }

        return switch (type) {
            case "circular" -> new CircularQueue<>(capacity);
            case "linked" -> new LinkedQueue<>();
            case "array" -> new ArrayQueue<>();
            default -> throw new ConfigException("Unknown queue type: " + type);
        };
    }
}
