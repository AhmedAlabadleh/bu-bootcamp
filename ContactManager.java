import java.util.*;

public class ContactManager {

    public static void main(String[] args) {

        HashMap<String, Contact> contacts = new HashMap<>();

        // Step 4: Add at least five contacts
        contacts.put("Ada Lovelace", new Contact("Ada Lovelace", "+1 617 555 0101"));
        contacts.put("Grace Hopper", new Contact("Grace Hopper", "+1 202 555 0147"));
        contacts.put("Alan Turing", new Contact("Alan Turing", "+44 20 7946 0958"));
        contacts.put("Katherine Johnson", new Contact("Katherine Johnson", "+1 757 555 0182"));
        contacts.put("Linus Torvalds", new Contact("Linus Torvalds", "+358 9 1234 567"));

        // Step 5: Look up a contact by name
        System.out.println("=== Contact Lookup ===");
        String searchName = "Ada Lovelace";
        Contact found = contacts.get(searchName);
        if (found == null) {
            System.out.println("Contact not found.");
        } else {
            System.out.println("Found: " + found);
        }

        // Test with a name that does not exist
        String missingName = "Marie Curie";
        Contact notFound = contacts.get(missingName);
        if (notFound == null) {
            System.out.println("Contact not found for: " + missingName);
        } else {
            System.out.println("Found: " + notFound);
        }

        // Step 6: Print sorted list
        ArrayList<Contact> sorted = new ArrayList<>(contacts.values());
        sorted.sort((a, b) -> a.getName().compareTo(b.getName()));

        System.out.println("\n=== All Contacts ===");
        for (Contact c : sorted) {
            System.out.println(c);
        }
    }
}