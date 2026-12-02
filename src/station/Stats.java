package station;

import cars.Car;
import cars.CarType;
import cars.Passengers;

public class Stats {

    private int electric = 0;
    private int gas = 0;
    private int peopleDining = 0;
    private int robotDining = 0;

    private int electricConsumption = 0;
    private int gasConsumption = 0;

    public void recordRefuel(Car car) {
        if (car.getType() == CarType.ELECTRIC) {
            electric++;
            electricConsumption += car.getConsumption();
        } else {
            gas++;
            gasConsumption += car.getConsumption();
        }
    }
    public void recordDinner(Car car){
        if (car.getPassengers() == Passengers.PEOPLE) {
            peopleDining++;
        } else {
            robotDining++;
        }
    }
    public int getElectric() {
        return electric;
    }

    public int getGas() {
        return gas;
    }

    public int getPeopleDining() {
        return peopleDining;
    }

    public int getRobotDining() {
        return robotDining;
    }

    public int getElectricConsumption() {
        return electricConsumption;
    }

    public int getGasConsumption() {
        return gasConsumption;
    }
}