package scorelogger;

import java.io.IOException;
import java.util.List;

public class ScoreSubmitter implements Runnable {
    private final List<Student> studentsToSubmit;
    private final ThreadSafeFileWriter writer;
    private final int delayMillis; 

    public ScoreSubmitter(List<Student> studentsToSubmit, ThreadSafeFileWriter writer, int delayMillis) {
        this.studentsToSubmit = studentsToSubmit;
        this.writer = writer;
        this.delayMillis = delayMillis;
    }

    @Override
    public void run() {
        for (Student s : studentsToSubmit) {
            try {
                writer.appendLine(s.toCsvLine());
                if (delayMillis > 0) {
                    Thread.sleep(delayMillis);
                }
            } catch (IOException e) {
                System.err.println("I/O error while writing: " + e.getMessage());
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}

