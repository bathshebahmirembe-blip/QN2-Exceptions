import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.File;

public class ReadFile {

    public static void main(String[] args) {
        // Helpful while debugging: shows exactly which folder Java is running from.
        System.out.println("Looking for data.txt in: " + new File("data.txt").getAbsolutePath());

        // try-with-resources: br is automatically closed when the block
        // exits, whether normally or because an exception was thrown.
        // No explicit close() or finally needed.
        try (BufferedReader br = new BufferedReader(new FileReader("data.txt"))) {
            String line = br.readLine();
            System.out.println(line);
        } catch (IOException e) {
            System.out.println("Could not read file: " + e.getMessage());
        }
    }
}