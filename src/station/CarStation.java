
package station;

import cars.Car;
import queues.Queue;

public class CarStation {

    private final String name;
    private final Queue<Car> queue;
    private final Refuelable fuel;
    private final Dineable dining;

    public CarStation(String name, Queue<Car> queue, Refuelable fuel, Dineable dining){
        this.name = name;
        this.queue = queue;
        this.fuel = fuel;
        this.dining = dining;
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
    }

    public void serveCars() {
        while (!queue.isEmpty()) {
            Car car = queue.dequeue();

            if (car.isDining()) {
                dining.serveDinner(car);
            }

            fuel.refuel(car);
        }
    }

    public String getName() {
        return name;
    }

    public boolean isFull() {
        return queue.isFull();
    }
}
