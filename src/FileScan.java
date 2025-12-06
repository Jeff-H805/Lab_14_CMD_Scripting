import javax.swing.*;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class FileScan {
    public static void main(String[] args) {
        File file;

        // Check if a command line argument is provided
        if (args.length > 0) {
            file = new File(args[0]);
            if (!file.exists()) {
                System.out.println("File not found: " + args[0]);
                return;
            }
        } else {
            // No argument → launch JFileChooser
            JFileChooser chooser = new JFileChooser();
            int result = chooser.showOpenDialog(null);
            if (result == JFileChooser.APPROVE_OPTION) {
                file = chooser.getSelectedFile();
            } else {
                System.out.println("No file selected.");
                return;
            }
        }

        // Scan the file
        scanFile(file);
    }

    public static void scanFile(File file) {
        int charCount = 0;
        int wordCount = 0;
        int lineCount = 0;

        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                lineCount++;
                charCount += line.length();
                wordCount += line.split("\\s+").length;
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
            return;
        }

        System.out.println("File: " + file.getName());
        System.out.println("Characters: " + charCount);
        System.out.println("Words: " + wordCount);
        System.out.println("Lines: " + lineCount);
    }
}
