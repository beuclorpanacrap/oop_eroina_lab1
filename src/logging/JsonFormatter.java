package logging;


import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class JsonFormatter implements Formatter {

    private String escapeJson(String text) {
        return text.replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "\\r")
                .replace("\t", "\\t");
    }

    @Override
    public String format(String name, LogLevel level, String message) {
        String time = LocalTime.now().format(
                DateTimeFormatter.ofPattern("HH:mm:ss")
        );

        return "{\"time\":\"" + time
                + "\",\"logger\":\"" + escapeJson(name)
                + "\",\"level\":\"" + level
                + "\",\"message\":\"" + escapeJson(message) + "\"}";
    }
}
