package station;

import cars.Car;
import cars.CarType;

public interface Refuelable {
    boolean accepts(CarType type);
    void refuel(Car car);
}
