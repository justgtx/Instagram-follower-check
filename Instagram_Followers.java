import java.io.*;
import java.util.LinkedHashSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
/*to use file name html(file recieved from instagram args[0]) then output file in args[1]
just write the name of it ex: david_followers.txt
*/
/**
 * Extracts Instagram usernames from URLs in a file.
 * Supports multiple URL patterns and removes duplicates.
 */
public class Instagram_Followers {

    public static void main(String[] args) {
        // Validate command line arguments
        if (args.length < 2) {
            System.err.println("Usage: java Instagram_Followers <input_file> <output_file>");
            System.exit(1);
        }

        String inputFile = args[0];
        String outputFile = args[1];

        // Use LinkedHashSet to maintain order and remove duplicates
        LinkedHashSet<String> usernames = new LinkedHashSet<>();

        // Enhanced regex patterns for various Instagram URL formats
        Pattern[] patterns = {
            Pattern.compile("https://www\\.instagram\\.com/_u/([A-Za-z0-9_.]+)"),
            Pattern.compile("https://www\\.instagram\\.com/([A-Za-z0-9_.]+)/?"),
            Pattern.compile("https://instagram\\.com/([A-Za-z0-9_.]+)/?")
        };

        // Read input file
        try (BufferedReader reader = new BufferedReader(new FileReader(inputFile))) {
            String line;
            int lineNumber = 0;

            // Process all lines (not just the first one)
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                
                // Try each pattern
                for (Pattern pattern : patterns) {
                    Matcher matcher = pattern.matcher(line);
                    
                    while (matcher.find()) {
                        String username = matcher.group(1);
                        
                        // Filter out common non-username paths
                        if (!isExcludedPath(username)) {
                            usernames.add(username);
                        }
                    }
                }
            }

            System.out.println("Processed " + lineNumber + " lines from " + inputFile);
            System.out.println("Found " + usernames.size() + " unique usernames");

        } catch (FileNotFoundException e) {
            System.err.println("Error: Input file '" + inputFile + "' not found");
            System.exit(1);
        } catch (IOException e) {
            System.err.println("Error reading input file: " + e.getMessage());
            System.exit(1);
        }

        // Write usernames to output file
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile))) {
            for (String user : usernames) {
                writer.write(user);
                writer.newLine();
            }
            System.out.println("Usernames successfully saved to " + outputFile);
        } catch (IOException e) {
            System.err.println("Error writing to output file: " + e.getMessage());
            System.exit(1);
        }
    }

    /**
     * Checks if the extracted path is a common Instagram route rather than a username
     */
    private static boolean isExcludedPath(String path) {
        String[] excludedPaths = {
            "explore", "accounts", "direct", "stories", "reels", 
            "p", "tv", "about", "support", "press", "api", "jobs",
            "privacy", "terms", "locations", "hashtag", "developer"
        };
        
        for (String excluded : excludedPaths) {
            if (path.equalsIgnoreCase(excluded)) {
                return true;
            }
        }
        return false;
    }
} 