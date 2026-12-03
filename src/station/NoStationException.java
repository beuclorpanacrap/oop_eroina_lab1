package station;

public class NoStationException extends RuntimeException {
    public NoStationException(String message) {
        super(message);
    }
}