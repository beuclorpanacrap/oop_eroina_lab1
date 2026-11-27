import java.io.IOException;

public class Main {
   public static void main(String[] args) {
      try {
         Config config = Config.load("logger.properties");
         LoggerFactory factory = new LoggerFactory(config);

         Logger logger = factory.createLogger("FactoryTest");

         logger.info("Testing configuration");
         logger.warn("Testing warning messages");
         logger.error("Testing error messages");
         logger.info("Found % items in % boxes", 5, 2);
         logger.info("User said \"Hello\"");

      } catch (IOException e) {
         System.err.println("Could not load configuration: " + e.getMessage());
      } catch (ConfigException e) {
         System.err.println("Invalid configuration: " + e.getMessage());
      }
   }
}
