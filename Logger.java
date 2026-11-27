enum LogLevel { TRACE, INFO, WARN, ERROR}

public class Logger {

    private LogLevel level = LogLevel.INFO;
    private final String name;
    private final Formatter formatter;
    private final Sink sink;


    public Logger(String name, Formatter formatter, Sink sink){
        this.name = name;
        this.formatter = formatter;
        this.sink = sink;
    }

    public void setLevel(LogLevel newLevel) {
        level = newLevel;
    }

    public void log(LogLevel msgLevel, String message, Object... args) {
        if (msgLevel.compareTo(level) < 0) return;
        sink.write(formatter.format(name, msgLevel, formatter.formatMessage(message, args)));
    }


    public void trace(String message, Object ... args) { log(LogLevel.TRACE, message, args); }
    public void info(String message, Object ... args)  { log(LogLevel.INFO, message, args); }
    public void warn(String message, Object ... args)  { log(LogLevel.WARN, message, args); }
    public void error(String message, Object ... args) { log(LogLevel.ERROR, message, args); }


}