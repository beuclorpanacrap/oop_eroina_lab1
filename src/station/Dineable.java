package station;

import cars.Car;
import cars.Passengers;

public interface Dineable {
    boolean accepts(Passengers passengers);
    void serveDinner(Car car);
}