// ContactReader.java
// This program reads contact information from a file and displays it in a formatted way

// Step 1: Import necessary packages for file I/O operations
// Hint: You'll need classes from java.io or java.nio.file packages
// You'll also need Scanner for user input
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.io.IOException;

public class ContactReader {
    public static void main(String[] args) {
        // Step 2: Create a Scanner object to read user input
        Scanner scanner = new Scanner(System.in);
        // Step 3: Prompt the user to enter the file name containing contacts
        // Example: "Enter the name of the contacts file:"
        System.out.println("Enter the name of the contact file:");
        
        // Step 4: Read the file name entered by the user
        String fileName = scanner.nextLine();
        int contactCount = 0;
        try {
            // Step 5: Create a FileReader or similar object to read the file
            // Hint: You can use FileReader, BufferedReader, or Files class
            BufferedReader reader = new BufferedReader(new FileReader(fileName));

            // Step 6: Read the file line by line
            // Hint: Use a loop to process each line
            String line;
            System.out.println("\n===== CONTACT LIST =====");
            while((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    // Step 7: Parse each line to extract name and phone number
                    // Hint: Use String methods like split() to separate by colon
                    String[] parts = line.split(":");
                    if (parts.length == 2) {
                        String name = parts[0].trim();
                        String phoneNumber = parts[1].trim();

                        // Step 8: Display the contact information in a formatted way
                        // Example: "Contact: John Doe | Phone: +1-555-123-4567"
                        System.out.println("Contact: " + name + " | Phone: " + phoneNumber);
                        contactCount++;
                    }
                } else {
                    System.out.println("Warning: Skipping improperly formated line: " + line);
                }
            }
            // Step 9: Close the file reader when done
            reader.close();
            System.out.println("\nTotal contacts read: " + contactCount);
        } catch (FileNotFoundException fnfe){
            System.err.println("Error: File not found - " + fileName);
            System.err.println("Please check the file name and path and try again.");
        } catch (IOException ioe){
            System.err.println("Error reading from file: " + ioe.getMessage());
        } catch (Exception e) {
            // Step 10: Handle exceptions appropriately
            // Display a user-friendly error message
            System.out.println("An unexpected error occurred: "+e.getMessage());
        }finally {
            scanner.close();
        }
    }
}
