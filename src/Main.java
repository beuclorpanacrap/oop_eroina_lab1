import cars.Car;
import cars.CarReader;
import cars.JsonCarReader;
import cars.LinesCarReader;
import config.Config;
import config.ConfigException;
import logging.Logger;
import logging.LoggerFactory;
import station.*;
import station.Stats;

import java.io.IOException;
import java.util.List;

public class Main {
   public static void main(String[] args) {
      try {
         String configFile = "stations-good.conf";

         if (args.length > 0) {
            configFile = args[0];
         } //java Main stations-good.conf

         Config config = Config.load(configFile);
         LoggerFactory factory = new LoggerFactory(config);
         Logger logger = factory.createLogger("FactoryTest");

         String input = config.getOr("input", "cars.txt");

         CarReader reader;

         if (input.endsWith(".json")) {
            reader = new JsonCarReader(logger);
         } else if (input.endsWith(".txt")) {
            reader = new LinesCarReader(logger);
         } else {
            throw new ConfigException(
                    "Unsupported file format: " + input
            );
         }

         List<Car> cars = reader.readCars(input);

         Stats stats = new Stats();

         StationFactory stationFactory = new StationFactory(config, stats, logger);

         List<CarStation> stations = stationFactory.createStations();

         int serveEvery = config.getPositiveInt("serve.every", 5);

         Dispatcher dispatcher =
                 new Dispatcher(stations, logger, serveEvery);

         int unserved = 0;

         for (Car car : cars) {
            try {
               dispatcher.dispatch(car);
            } catch (NoStationException e) {
               logger.error(e.getMessage());
               unserved++;
            }
         }

         dispatcher.finish();
         stats.printStats();
         logger.info("Final Statistics: " + stats.getSummary());

         System.out.println("Valid cars: " + cars.size());
         System.out.println("Rejected cars: " + reader.getRejectedCount());
         System.out.println("Served cars: " + (cars.size() - unserved));
         System.out.println("Unserved cars: " + unserved);

      } catch (IOException e) {
         System.err.println("File error: " + e.getMessage());

      } catch (ConfigException e) {
         System.err.println("Configuration error: " + e.getMessage());

      }
   }
}
