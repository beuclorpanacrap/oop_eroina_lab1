package cars;

public class Car {

    private final int id;
    private final CarType type;
    private final Passengers passengers;
    private final boolean isDining;
    private final int consumption;

    public Car(int id, CarType type, Passengers passengers,
               boolean isDining, int consumption) {

        this.id = id;
        this.type = type;
        this.passengers = passengers;
        this.isDining = isDining;
        this.consumption = consumption;
    }

    public int getId() {
        return this.id;
    }

    public CarType getType() {
        return this.type;
    }

    public Passengers getPassengers() {
        return passengers;
    }

    public boolean isDining() {
        return isDining;
    }
    public int getConsumption() {
    return consumption;
    }
}

