package FILEHANDELLING;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class FileModifierUtil {
    public static void modifyFile(String fileName, Scanner scanner) {
        try {
            // Read original content
            BufferedReader reader = new BufferedReader(new FileReader(fileName));
            StringBuilder content = new StringBuilder();
            String line;

            while ((line = reader.readLine()) != null) {
                content.append(line).append("\n");
            }
            reader.close();

            // Get input for modification
            System.out.print("Enter word to replace: ");
            String oldWord = scanner.nextLine();
            System.out.print("Enter new word: ");
            String newWord = scanner.nextLine();

            // Replace and write back
            String modifiedContent = content.toString().replace(oldWord, newWord);
            FileWriter writer = new FileWriter(fileName);
            writer.write(modifiedContent);
            writer.close();

            System.out.println("File modified successfully.");
        } catch (IOException e) {
            System.out.println("Error modifying file.");
        }
    }
}
