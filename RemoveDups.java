//hollywood many or may not fully work all the time or you see a name pop up twice this is to fully filter that file
import java.io.*;
import java.util.*;

public class RemoveDups {

    public static void main(String[] args) {
        // Use a LinkedHashSet to remove duplicates and keep insertion order
        Set<String> uniqueUsernames = new LinkedHashSet<>();

        String inputFile = "input.txt";
        String outputFile = "output.txt";

        // Read usernames from the input file
        try (BufferedReader reader = new BufferedReader(new FileReader(inputFile))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty()) {
                    uniqueUsernames.add(line);
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading input file: " + e.getMessage());
            return;
        }

        // Write unique usernames to the output file
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile))) {
            for (String username : uniqueUsernames) {
                writer.write(username);
                writer.newLine();
            }
            System.out.println("Unique usernames saved to " + outputFile);
        } catch (IOException e) {
            System.out.println("Error writing output file: " + e.getMessage());
        }
    }
}
