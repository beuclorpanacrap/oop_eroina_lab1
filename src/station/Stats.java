package station;

import cars.Car;
import cars.CarType;
import cars.Passengers;

public class Stats {

    private int people = 0;
    private int robots = 0;
    private int dining = 0;
    private int notDining = 0;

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
        if (car.getPassengers() == Passengers.PEOPLE) {
            people++;
        } else {
            robots++;
        }

        if (car.isDining()) {
            dining++;
        } else {
            notDining++;
        }
    }
    public void recordDinner(Car car){
        if (car.getPassengers() == Passengers.PEOPLE) {
            peopleDining++;
        } else {
            robotDining++;
        }
    }

    public int getPeople() { return people;}
    public int getRobots() {return robots;}

    public int getDining() {return dining;}

    public int getNotDining() {return notDining;}

    public void printStats() {
        System.out.println("ELECTRIC: " + electric);
        System.out.println("GAS: " + gas);
        System.out.println("PEOPLE: " + people);
        System.out.println("ROBOTS: " + robots);
        System.out.println("DINING: " + dining);
        System.out.println("NOT_DINING: " + notDining);

        System.out.println("DINING_BY:");
        System.out.println("  PEOPLE: " + peopleDining);
        System.out.println("  ROBOTS: " + robotDining);

        System.out.println("CONSUMPTION:");
        System.out.println("  ELECTRIC: " + electricConsumption);
        System.out.println("  GAS: " + gasConsumption);
    }
    public String getSummary() {
        return "ELECTRIC: " + electric
                + ", GAS: " + gas
                + ", PEOPLE: " + people
                + ", ROBOTS: " + robots
                + ", DINING: " + dining
                + ", NOT_DINING: " + notDining
                + ", DINING_BY PEOPLE: " + peopleDining
                + ", DINING_BY ROBOTS: " + robotDining
                + ", CONSUMPTION ELECTRIC: " + electricConsumption
                + ", CONSUMPTION GAS: " + gasConsumption;
    }
}