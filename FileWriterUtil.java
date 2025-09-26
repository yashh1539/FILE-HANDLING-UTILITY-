package FILEHANDELLING;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class FileWriterUtil {
    public static void writeFile(String fileName, Scanner scanner) {
        try {
            System.out.println("Enter text to write to the file:");
            String content = scanner.nextLine();
            FileWriter writer = new FileWriter(fileName);
            writer.write(content);
            writer.close();
            System.out.println("Content written successfully.");
        } catch (IOException e) {
            System.out.println("Error writing to file.");
        }
    }
}
