package scorelogger;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;


public class ScoreLoggerTest {
    private final Path testFile = Path.of("test_scores.csv");

    @AfterEach
    public void cleanup() throws IOException {
        if (Files.exists(testFile)) {
            Files.delete(testFile);
        }
    }

    @Test
    public void testMultipleThreadsWriteAndFileContainsAllLines() throws InterruptedException, IOException {
        ThreadSafeFileWriter writer = new ThreadSafeFileWriter(testFile);

        Student a = new Student("TestA", "T001", 70);
        Student b = new Student("TestB", "T002", 80);
        Student c = new Student("TestC", "T003", 90);
        Student d = new Student("TestD", "T004", 60);

        ScoreSubmitter r1 = new ScoreSubmitter(Arrays.asList(a, b), writer, 10);
        ScoreSubmitter r2 = new ScoreSubmitter(Arrays.asList(c, d), writer, 5);

        Thread t1 = new Thread(r1);
        Thread t2 = new Thread(r2);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        assertTrue(Files.exists(testFile), "Output file should have been created");

        List<String> lines = Files.readAllLines(testFile);
        assertEquals(4, lines.size(), "File should contain 4 lines (4 student records)");

        assertTrue(lines.contains(a.toCsvLine()), "File must contain TestA");
        assertTrue(lines.contains(b.toCsvLine()), "File must contain TestB");
        assertTrue(lines.contains(c.toCsvLine()), "File must contain TestC");
        assertTrue(lines.contains(d.toCsvLine()), "File must contain TestD");
    }
}
