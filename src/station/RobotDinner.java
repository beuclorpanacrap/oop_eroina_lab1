package station;

import cars.Car;
import cars.Passengers;
import logging.Logger;

public class RobotDinner implements Dineable {

    private final Stats stats;
    private final Logger logger;

    public RobotDinner(Stats stats, Logger logger) {
        this.stats = stats;
        this.logger = logger;
    }

    @Override
    public boolean accepts(Passengers passengers) {
        return passengers == Passengers.ROBOTS;
    }

    @Override
    public void serveDinner(Car car) {
        logger.info("Serving dinner to robots in car " + car.getId());
        stats.recordDinner(car);
    }
}
