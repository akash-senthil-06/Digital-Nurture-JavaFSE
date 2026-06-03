package Exercise22;

import java.io.FileWriter;
import java.io.IOException;

public class FileWriteDemo {

    public static void main(String[] args) {
        // target file path
        String destination = "sample_output.txt";
        // content we want to write
        String[] lines = {
            "Hello there! This is a sample file.",
            "We are learning Java File I/O operations.",
            "FileWriter makes it easy to write character data.",
            "Each call to write() appends to the stream.",
            "-- End of demonstration --"
        };

        FileWriter writer = null;
        try {
            // create FileWriter - second arg false means overwrite mode
            writer = new FileWriter(destination, false);

            for (String currentLine : lines) {
                writer.write(currentLine);
                writer.write(System.lineSeparator());
            }

            System.out.println(">> Data written successfully to " + destination);
        } catch (IOException ex) {
            System.err.println("An I/O error occurred: " + ex.getMessage());
        } finally {
            // always close the writer to release resources
            if (writer != null) {
                try {
                    writer.close();
                    System.out.println(">> FileWriter closed.");
                } catch (IOException ex) {
                    System.err.println("Failed to close writer: " + ex.getMessage());
                }
            }
        }
    }
}
