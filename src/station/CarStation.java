
package station;

import cars.Car;
import queues.Queue;
import logging.Logger;

public class CarStation {

    private final String name;
    private final Queue<Car> queue;
    private final Refuelable fuel;
    private final Dineable dining;
    private final Logger logger;

    public CarStation(String name, Queue<Car> queue,
                      Refuelable fuel, Dineable dining, Logger logger) {
        this.name = name;
        this.queue = queue;
        this.fuel = fuel;
        this.dining = dining;
        this.logger = logger;
    }

    public boolean canServe(Car car) {
        if (!fuel.accepts(car.getType())) {
            return false;
        }

        if (car.isDining() &&
                !dining.accepts(car.getPassengers())) {
            return false;
        }

        return true;
    }

    public void addCar(Car car) {
        queue.enqueue(car);
        logger.trace("Car " + car.getId() + " added to station " + name + " queue");
    }

    public void serveCars() {
        int served = 0;

        while (!queue.isEmpty()) {
            Car car = queue.dequeue();

            if (car.isDining()) {
                dining.serveDinner(car);
            }

            fuel.refuel(car);
            served++;
        }

        if (served > 0) {
            logger.info("Station " + name + " served " + served + " cars");
        }
    }

    public String getName() {
        return name;
    }

    public boolean isFull() {
        return queue.isFull();
    }
}
