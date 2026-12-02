import cars.Car;
import cars.CarReader;
import cars.JsonCarReader;
import cars.LinesCarReader;
import config.Config;
import config.ConfigException;
import logging.Logger;
import logging.LoggerFactory;
import station.Stats;
import station.StationFactory;
import station.CarStation;

import java.io.IOException;
import java.util.List;

public class Main {
   public static void main(String[] args) {
      try {
         Config config = Config.load("logger.properties");
         LoggerFactory factory = new LoggerFactory(config);
         Logger logger = factory.createLogger("FactoryTest");

         String input = config.getOr("input", "cars.txt");

         CarReader reader;

         if (input.endsWith(".json")) {
            reader = new JsonCarReader(logger);
         } else if (input.endsWith(".txt")) {
            reader = new LinesCarReader(logger);
         } else {
            throw new ConfigException("Unsupported file format: " + input);
         }

         List<Car> cars = reader.readCars(input);

         System.out.println("Valid cars: " + cars.size());
         System.out.println("Rejected cars: " + reader.getRejectedCount());

         Stats stats = new Stats();

         StationFactory stationFactory =
                 new StationFactory(config, stats, logger);

         List<CarStation> stations = stationFactory.createStations();

      } catch (IOException e) {
         System.err.println("File error: " + e.getMessage());

      } catch (ConfigException e) {
         System.err.println("Configuration error: " + e.getMessage());
      }
   }
}
