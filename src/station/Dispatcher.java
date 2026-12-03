package station;

import cars.Car;
import logging.Logger;
import java.util.List;

public class Dispatcher {

    private final List<CarStation> stations;
    private final Logger logger;
    private final int serveEvery;
    private int processed = 0;

    public Dispatcher(List<CarStation> stations, Logger logger, int serveEvery) {
        if (serveEvery <= 0) {
            throw new IllegalArgumentException(
                    "serve.every must be positive"
            );
        }

        this.stations = stations;
        this.logger = logger;
        this.serveEvery = serveEvery;
    }

    public void dispatch(Car car) {
        try {
            boolean assigned = false;

            for (CarStation station : stations) {
                if (!station.canServe(car)) {
                    continue;
                }

                if (station.isFull()) {
                    logger.warn("Station " + station.getName()
                            + " is full");
                    continue;
                }

                station.addCar(car);
                logger.info("Car " + car.getId()
                        + " assigned to " + station.getName());
                assigned = true;
                break;
            }

            if (!assigned) {
                throw new NoStationException(
                        "No available station for car " + car.getId()
                );
            }
        } finally {
            processed++;

            if (processed % serveEvery == 0) {
                serveAll();
            }
        }
    }

    public void serveAll() {
        for (CarStation station : stations) {
            station.serveCars();
        }
    }

    public void finish() {
        serveAll();
    }
}
