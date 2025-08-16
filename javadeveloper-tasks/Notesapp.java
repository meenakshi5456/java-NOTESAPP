import java.io.*;
import java.util.Scanner;

public class Notesapp {
    private static final String FILE_NAME = "notes.txt";

    // Write notes to file
    public static void writeNote(String note, boolean append) {
        try (FileWriter fw = new FileWriter(FILE_NAME, append);
             BufferedWriter bw = new BufferedWriter(fw)) {
            bw.write(note);
            bw.newLine();
            System.out.println("Note saved successfully!");
        } catch (IOException e) {
            System.out.println(" Error writing note: " + e.getMessage());
        }
    }

    // Read notes from file
    public static void readNotes() {
        try (FileReader fr = new FileReader(FILE_NAME);
             BufferedReader br = new BufferedReader(fr)) {
            String line;
            System.out.println("\nNotes:");
            while ((line = br.readLine()) != null) {
                System.out.println(" " + line);
            }
        } catch (FileNotFoundException e) {
            System.out.println(" No notes found. Start writing!");
        } catch (IOException e) {
            System.out.println("Error reading notes: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n===== NOTES APP =====");
            System.out.println("1. Write Note (append)");
            System.out.println("2. Overwrite Notes");
            System.out.println("3. Read Notes");
            System.out.println("4. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    System.out.print("Enter your note: ");
                    String note1 = sc.nextLine();
                    writeNote(note1, true);
                    break;
                case 2:
                    System.out.print("Enter your note: ");
                    String note2 = sc.nextLine();
                    writeNote(note2, false); 
                    break;
                case 3:
                    readNotes();
                    break;
                case 4:
                    System.out.println("Exiting...");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
