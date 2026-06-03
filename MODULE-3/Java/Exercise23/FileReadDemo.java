package Exercise23;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class FileReadDemo {

    public static void main(String[] args) {
        // file to read from
        String sourceFile = "sample_output.txt";
        String currentLine;

        // try-with-resources - automatically closes the reader
        try (BufferedReader buffReader = new BufferedReader(new FileReader(sourceFile))) {

            System.out.println("=== File Contents ===");
            // keep reading until we hit null (end of file)
            while ((currentLine = buffReader.readLine()) != null) {
                System.out.println(currentLine);
            }
            System.out.println("=== End of File ===");

        } catch (IOException ex) {
            System.err.println("Error reading file: " + ex.getMessage());
        }

        System.out.println(">> File reading completed.");
    }
}
