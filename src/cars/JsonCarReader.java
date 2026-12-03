package cars;

import logging.Logger;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import java.nio.file.Files;
import java.nio.file.Path;
import com.google.gson.JsonObject;

public class JsonCarReader implements CarReader {
    private final Logger logger;
    private int rejectedCount = 0;
    public JsonCarReader(Logger logger) {
        this.logger = logger;
    }
    @Override
    public List<Car> readCars(String fileName) throws IOException {
        List<Car> cars = new ArrayList<>();
        String content = Files.readString(Path.of(fileName));
        JsonArray entries = JsonParser.parseString(content).getAsJsonArray();

        rejectedCount = 0;

        for (JsonElement entry : entries) {
            try {
                Car car = parseCar(entry);
                cars.add(car);
                logger.trace("Read car " + car.getId());

            } catch (InvalidCarException e) {
                rejectedCount++;
                logger.error("Car rejected: " + e.getMessage());
            }
        }
        return cars;
    }

    private Car parseCar(JsonElement entry) throws InvalidCarException {

        if (!entry.isJsonObject()) {
            throw new InvalidCarException("Car entry is not a JSON object");
        }

        JsonObject object = entry.getAsJsonObject();

        String[] fields = {
                "id", "type", "passengers", "isDining", "consumption"
        };

        for (String field : fields) {
            if (!object.has(field) || object.get(field).isJsonNull()) {
                throw new InvalidCarException(
                        "Missing or null field: " + field
                );
            }
        }

        int id;
        CarType type;
        Passengers passengers;
        boolean isDining;
        int consumption;

        try {
            id = object.get("id").getAsInt();
            type = CarType.valueOf(object.get("type").getAsString());
            passengers = Passengers.valueOf(object.get("passengers").getAsString());
            consumption = object.get("consumption").getAsInt();

        } catch (RuntimeException e) {
            throw new InvalidCarException("Invalid car data: " + object);
        }

        JsonElement diningValue = object.get("isDining");

        if (!diningValue.isJsonPrimitive()
                || !diningValue.getAsJsonPrimitive().isBoolean()) {
            throw new InvalidCarException("Car " + id + ": invalid dining value");
        }

        isDining = diningValue.getAsBoolean();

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
