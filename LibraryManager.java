import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Scanner;

public class LibraryManager {

    // ArrayList to maintain the ordered catalog of book titles
    private ArrayList<String> bookList = new ArrayList<>();
    
    // HashMap for instant status lookups (Key: Book Title -> Value: Status)
    private HashMap<String, String> bookStatusMap = new HashMap<>();

    // 1. Add a new book to the library
    public void addBook(String title) {
        // Prevent duplicates by checking the HashMap
        if (bookStatusMap.containsKey(title)) {
            System.out.println("❌ \"" + title + "\" already exists in the catalog.");
            return;
        }
        
        bookList.add(title);
        bookStatusMap.put(title, "Available"); // Default status
        System.out.println("✅ Added: \"" + title + "\" (Status: Available)");
    }

    // 2. Search for a book and print its availability
    public void searchBook(String title) {
        if (bookStatusMap.containsKey(title)) {
            String status = bookStatusMap.get(title);
            System.out.println("🔍 Result: \"" + title + "\" is currently [" + status + "].");
        } else {
            System.out.println("❌ Sorry, \"" + title + "\" is not in this library.");
        }
    }

    // 3. Remove a book completely using an Iterator (Core Skill)
    public void removeBook(String title) {
        Iterator<String> iterator = bookList.iterator();
        boolean removed = false;

        // Safely loop through the ArrayList using the iterator
        while (iterator.hasNext()) {
            String currentBook = iterator.next();
            
            // Case-insensitive comparison makes it more user-friendly
            if (currentBook.equalsIgnoreCase(title)) {
                iterator.remove(); // Removes safely from the ArrayList
                bookStatusMap.remove(currentBook); // Clear it from the HashMap too
                removed = true;
                System.out.println("🗑️ Successfully removed \"" + currentBook + "\" from the system.");
                break; // Exit early since we found and removed it
            }
        }

        if (!removed) {
            System.out.println("❌ Could not remove. \"" + title + "\" was not found.");
        }
    }

    // Optional helper to view the whole catalog
    public void displayCatalog() {
        if (bookList.isEmpty()) {
            System.out.println("The library is currently empty.");
            return;
        }
        System.out.println("\n--- Library Catalog ---");
        for (String book : bookList) {
            System.out.println("- " + book + " [" + bookStatusMap.get(book) + "]");
        }
    }

    public static void main(String[] args) {
        LibraryManager library = new LibraryManager();
        Scanner scanner = new Scanner(System.in);
        
        // Seeding some initial data
        library.addBook("The Hobbit");
        library.addBook("1984");
        library.addBook("Dune");
        
        // Quick simulation of a user menu
        while (true) {
            System.out.println("\nWhat would you like to do? (1: Add, 2: Search, 3: Remove, 4: View All, 5: Exit)");
            System.out.print("Choice: ");
            String choice = scanner.nextLine().trim();

            if (choice.equals("5")) {
                System.out.println("Goodbye!");
                break;
            }

            switch (choice) {
                case "1":
                    System.out.print("Enter book title to add: ");
                    String newBook = scanner.nextLine().trim();
                    library.addBook(newBook);
                    break;
                case "2":
                    System.out.print("Enter book title to search: ");
                    String searchTitle = scanner.nextLine().trim();
                    library.searchBook(searchTitle);
                    break;
                case "3":
                    System.out.print("Enter book title to remove: ");
                    String removeTitle = scanner.nextLine().trim();
                    library.removeBook(removeTitle);
                    break;
                case "4":
                    library.displayCatalog();
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
        scanner.close();
    }
}