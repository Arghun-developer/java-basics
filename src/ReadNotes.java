import  java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class ReadNotes {
    void main() throws IOException {
        try {
            String notes = Files.readString(Paths.get("notes.txt"));
            System.out.println("Notes content:\n" + notes);
        } catch (IOException e) {
            System.out.println("Error reading notes: " + e.getMessage());
        }

        System.out.println("End of ReadNotes main method.");
    }
}
