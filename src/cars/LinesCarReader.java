package cars;

import logging.Logger;


import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.nio.file.Files;
import java.nio.file.Path;

public class LinesCarReader implements CarReader {
    private final Logger logger;
    private int rejectedCount = 0;

    public LinesCarReader(Logger logger) {
        this.logger = logger;
    }
    @Override
    public List<Car> readCars(String fileName) throws IOException {

        List<Car> cars = new ArrayList<>();
        List<String> lines = Files.readAllLines(Path.of(fileName));
        rejectedCount = 0;

        for (String line : lines) {
            try {
                Car car = parseCar(line);
                cars.add(car);
                logger.trace("Read car " + car.getId());

            } catch (InvalidCarException e) {
                rejectedCount++;
                logger.error("Car rejected: " + e.getMessage());
            }
        } return cars;
    }

    private Car parseCar(String line) throws InvalidCarException {
        String[] parts = line.trim().split("\\s+");

        if (parts.length != 5) {
            throw new InvalidCarException(
                    "Expected 5 fields, got " + parts.length);}

        int id;
        CarType type;
        Passengers passengers;
        boolean isDining;
        int consumption;


        try {
            id = Integer.parseInt(parts[0]);
        } catch (NumberFormatException e) {
            throw new InvalidCarException("Invalid car ID: " + parts[0]);
        }

        try {
            type = CarType.valueOf(parts[1]);
        } catch (IllegalArgumentException e) {
            throw new InvalidCarException(
                    "Car " + id + ": unknown type " + parts[1]
            );
        }

        try {
            passengers = Passengers.valueOf(parts[2]);
        } catch (IllegalArgumentException e) {
            throw new InvalidCarException(
                    "Car " + id + ": invalid passengers " + parts[2]
            );
        }

        try {
            consumption = Integer.parseInt(parts[4]);
        } catch (NumberFormatException e) {
            throw new InvalidCarException(
                    "Car " + id + ": invalid consumption " + parts[4]
            );
        }
        if (!parts[3].equals("true") && !parts[3].equals("false")) {
            throw new InvalidCarException(
                    "Car " + id + ": invalid dining value " + parts[3]
            );
        }

        isDining = Boolean.parseBoolean(parts[3]);

        if (consumption < 0) {
            throw new InvalidCarException(
                    "Car " + id + ": negative consumption"
            );
        }

        return new Car(id, type, passengers, isDining, consumption);
    }

    public int getRejectedCount() {
        return rejectedCount;
    }
}
