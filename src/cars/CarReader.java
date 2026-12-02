package cars;

import java.io.IOException;
import java.util.List;
public interface CarReader {
    List<Car> readCars(String filename) throws IOException;
    int getRejectedCount();
}
