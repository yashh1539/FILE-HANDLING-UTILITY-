package FILEHANDELLING;

import java.util.Scanner;

// Main application class
public class MainApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String fileName = "example.txt";

        while (true) {
            FileMenu.showMenu();
            int choice = scanner.nextInt();
            scanner.nextLine();  // consume newline

            switch (choice) {
                case 1:
                    FileWriterUtil.writeFile(fileName, scanner);
                    break;
                case 2:
                    FileReaderUtil.readFile(fileName);
                    break;
                case 3:
                    FileModifierUtil.modifyFile(fileName, scanner);
                    break;
                case 4:
                    System.out.println("Exiting program.");
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
