package Dependency;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

class FileReader {
    public static void main(String[] args) {
        read("C:\\Users\\ADMIN\\Desktop\\java\\Dependency\\file.txt");

    }

    public static void read(String f) {

        try {
            // Specify the file path
            Path filePath = Path.of(f);

            // Read the entire file as a single String
            String content = Files.readString(filePath);
            System.out.println(content);

        } catch (IOException e) {
            System.err.println("Could not read the file: " + e.getMessage());
        }

    }

}
