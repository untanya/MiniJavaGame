package utils;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public record LogReader(String pathFile) {

    public void readAll() {
        try (FileReader fileReader = new FileReader(pathFile);
             BufferedReader bufferedReader = new BufferedReader(fileReader)) {

            String line;
            while ((line = bufferedReader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Error reading log: " + e.getMessage());
        }
    }

    public void tail(int n) {
        try (BufferedReader reader = new BufferedReader(new FileReader(pathFile))) {
            String[] buffer = new String[n];
            int count = 0;
            String line;
            while ((line = reader.readLine()) != null) {
                buffer[count % n] = line;
                count++;
            }
            int start = count > n ? count - n : 0;
            for (int i = start; i < count; i++) {
                System.out.println(buffer[i % n]);
            }
        } catch (IOException e) {
            System.out.println("Error reading log: " + e.getMessage());
        }
    }

}
