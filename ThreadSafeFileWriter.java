package scorelogger;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class ThreadSafeFileWriter {
    private final Path filePath;
    private final Object lock = new Object();

    public ThreadSafeFileWriter(Path filePath) {
        this.filePath = filePath;
    }

    public void appendLine(String line) throws IOException {
        synchronized (lock) {
            try (BufferedWriter writer = Files.newBufferedWriter(filePath,
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND)) {
                writer.write(line);
                writer.newLine();
            }
        }
    }
}

