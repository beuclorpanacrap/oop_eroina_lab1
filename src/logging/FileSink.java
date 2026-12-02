package logging;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.io.IOException;

public class FileSink implements Sink {
    private final String fileName;

    public FileSink(String fileName) {
        this.fileName = fileName;
    }

    @Override
    public void write(String line) {
        try {
            Files.writeString(Path.of(fileName),
                    line + System.lineSeparator(),
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND);
        } catch (IOException e) {
            System.err.println("Failed to write log: " + e.getMessage());
        }
    }
}