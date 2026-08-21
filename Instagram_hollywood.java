import java.io.*;
import java.util.HashSet;
import java.util.Set;

/**
 * Compares two text files containing usernames (one per line).
 * Finds and writes differences to an output file.
 * 
 * Usage: java Instagram_Followers <file1> <file2> <output_file>
 * Example: java Instagram_Followers following.txt followers.txt differences.txt
 * difference.txt file being written so could be wtv just must end with txt
 */
public class Instagram_hollywood {

    public static void main(String[] args) {
        // Validate command line arguments
        if (args.length < 3) {
            System.err.println("Usage: java Instagram_Followers <file1> <file2> <output_file>");
            System.err.println("Example: java Instagram_Followers followings.txt followers.txt differences.txt");
            System.exit(1);
        }

        String file1 = args[0];
        String file2 = args[1];
        String outputFile = args[2];

        // Read both files
        Set<String> list1 = readUsernamesFromFile(file1);
        Set<String> list2 = readUsernamesFromFile(file2);

        if (list1 == null || list2 == null) {
            System.exit(1);
        }

        // Find usernames only in file1
        Set<String> onlyInFile1 = new HashSet<>(list1);
        onlyInFile1.removeAll(list2);

        // Find usernames only in file2
        Set<String> onlyInFile2 = new HashSet<>(list2);
        onlyInFile2.removeAll(list1);

        int totalDifferences = onlyInFile1.size() + onlyInFile2.size();

        // Display to console
        System.out.println("\n=== COMPARISON RESULTS ===");
        System.out.println("Total in " + file1 + ": " + list1.size());
        System.out.println("Total in " + file2 + ": " + list2.size());
        System.out.println("Total differences: " + totalDifferences);
        System.out.println();

        if (!onlyInFile1.isEmpty()) {
            System.out.println("Only in " + file1 + " (" + onlyInFile1.size() + "):");
            for (String user : onlyInFile1) {
                System.out.println("  " + user + " - " + file1);
            }
            System.out.println();
        }
        
        if (!onlyInFile2.isEmpty()) {
            System.out.println("Only in " + file2 + " (" + onlyInFile2.size() + "):");
            for (String user : onlyInFile2) {
                System.out.println("  " + user + " - " + file2);
            }
            System.out.println();
        }

        // Write to output file
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile))) {
            
            // Write usernames only in file1
            for (String user : onlyInFile1) {
                writer.write(user + " - " + file1);
                writer.newLine();
            }

            // Write usernames only in file2
            for (String user : onlyInFile2) {
                writer.write(user + " - " + file2);
                writer.newLine();
            }

            System.out.println("Differences written to " + outputFile);
            
        } catch (IOException e) {
            System.err.println("Error writing to output file: " + e.getMessage());
            System.exit(1);
        }
    }

    /**
     * Reads usernames from a file (one per line)
     */
    private static Set<String> readUsernamesFromFile(String filename) {
        Set<String> usernames = new HashSet<>();
        
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty()) {
                    usernames.add(line);
                }
            }
            System.out.println("Loaded " + usernames.size() + " usernames from " + filename);
        } catch (FileNotFoundException e) {
            System.err.println("Error: File '" + filename + "' not found");
            return null;
        } catch (IOException e) {
            System.err.println("Error reading file '" + filename + "': " + e.getMessage());
            return null;
        }
        
        return usernames;
    }
}