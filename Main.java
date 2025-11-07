package scorelogger;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) throws InterruptedException, IOException {
        Path outFile = Path.of("scores.csv");

        if (Files.exists(outFile)) {
            Files.delete(outFile);
        }

        ThreadSafeFileWriter writer = new ThreadSafeFileWriter(outFile);

        Student s1 = new Student("Namith", "1171", 97);
        Student s2 = new Student("Sagar", "1174", 89);
        Student s3 = new Student("Pavan", "1173", 78);
        Student s4 = new Student("Uthkarsh", "1178", 88);

        
        ScoreSubmitter submitter1 = new ScoreSubmitter(Arrays.asList(s1, s2), writer, 50);
        ScoreSubmitter submitter2 = new ScoreSubmitter(Arrays.asList(s3, s4), writer, 30);

        Thread t1 = new Thread(submitter1, "Submitter-1");
        Thread t2 = new Thread(submitter2, "Submitter-2");

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("All submissions finished. File 'scores.csv' contents:");
        Files.lines(outFile).forEach(System.out::println);
    }
}

