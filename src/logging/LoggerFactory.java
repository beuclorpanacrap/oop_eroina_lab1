package logging;

import config.Config;
import config.ConfigException;


import java.util.ArrayList;

public class LoggerFactory {

    private final Config config;

    public LoggerFactory(Config config) {
        this.config = config;
    }

    public static Formatter createFormatter(String type) {
        if (type.equals("json")) {
            return new JsonFormatter();
        } else if (type.equals("pattern")) {
            return new PatternFormatter();
        } else {
            throw new ConfigException("Unknown formatter: " + type);
        }
    }

    public static Sink createSink(String type, String filename) {
        if (type.equals("file")) {
            if (filename == null || filename.isBlank()) {
                throw new ConfigException("Filename cannot be empty");
            }
            return new FileSink(filename);
        }

        throw new ConfigException("Unknown sink: " + type);
    }

    public static Sink createSink(String type) {
        if (type.equals("console")) {
            return new ConsoleSink();
        } else {
            throw new ConfigException("Unknown sink: " + type);
        }
    }

    public Logger createLogger(String name) {
        ArrayList<String> warnings = new ArrayList<>();

        if (config.get("log.format") == null) {
            warnings.add("log.format missing, using pattern");
        }

        String formatterType = config.getOr("log.format", "pattern");

        if (formatterType == null || formatterType.isBlank()) {
            throw new ConfigException("Missing formatter type");
        }

        Formatter formatter = createFormatter(formatterType);

        if (formatter instanceof PatternFormatter patternFormatter) {
            if (config.get("log.pattern") == null) {
                warnings.add("log.pattern missing, using default pattern");
            }

            patternFormatter.setFormat(
                    config.getOr("log.pattern", "[%t] [%l] %n: %m")
            );
        }

        if (config.get("log.level") == null) {
            warnings.add("log.level missing, using INFO");
        }

        String levelText = config.getOr("log.level", "INFO");
        LogLevel level;

        if (levelText == null || levelText.isBlank()) {
            throw new ConfigException("Log level is missing");
        }

        try {
            level = LogLevel.valueOf(levelText);
        } catch (IllegalArgumentException e) {
            throw new ConfigException("Invalid log level: " + levelText, e);
        }

        if (config.get("log.sinks") == null) {
            warnings.add("log.sinks missing, using console");
        }

        String[] sinkTypes = config.getOr("log.sinks", "console").split(",");
        ArrayList<Sink> sinks = new ArrayList<>();

        for (String type : sinkTypes) {
            type = type.trim();

            if (type.equals("console")) {
                sinks.add(createSink(type));
            } else if (type.equals("file")) {
                sinks.add(createSink(type, config.get("log.file")));
            } else {
                throw new ConfigException("Unknown sink: " + type);
            }
        }

        Sink sink = new MultiSink(sinks);

        Logger logger = new Logger(name, formatter, sink);
        logger.setLevel(level);

        for (String warning : warnings) {
            logger.warn(warning);
        }
        return logger;
    }
}
