package utils;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

public class Logger {
    private final String pathFile;

    public Logger(String pathFile) {
        this.pathFile = pathFile;
        ensureFileExists();
    }

    /**
     * Ensures that the log file and its parent directories exist.
     */
    private void ensureFileExists() {
        try {
            File file = new File(pathFile);
            File parent = file.getParentFile();

            if (parent != null && !parent.exists()) {
                if (parent.mkdirs()) {
                    System.out.println("Created missing directories: " + parent.getPath());
                }
            }

            if (!file.exists()) {
                if (file.createNewFile()) {
                    System.out.println("Created new log file: " + file.getPath());
                }
            }
        } catch (IOException e) {
            System.out.println("Error creating log file: " + e.getMessage());
        }
    }

    /**
     * Writes a message to the log file and prints it to the console.
     */
    public void log(String level, String message) {
        String formatted = STR."\{LocalDateTime.now()} [\{level}] \{message}";
        try (FileWriter fileWriter = new FileWriter(pathFile, true)) { // append mode
            fileWriter.write(STR."""
\{formatted}
""");
        } catch (IOException e) {
            System.out.println(STR."Error writing log: \{e.getMessage()}");
        }
        System.out.println(formatted); // always mirror to console
    }

    // Helper methods for common log levels
    public void combat(String message) { log("COMBAT", message); }
    public void info(String message) { log("INFO", message); }
    public void error(String message) { log("ERROR", message); }
}
