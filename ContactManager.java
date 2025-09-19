import java.io.*;
import java.util.*;

class Contact implements Comparable<Contact> {
    String name, phone, email;

    Contact(String name, String phone, String email) {
        this.name = name;
        this.phone = phone;
        this.email = email;
    }

    @Override
    public String toString() {
        return name + " | " + phone + " | " + email;
    }

    @Override
    public int compareTo(Contact c) {
        return this.name.compareToIgnoreCase(c.name);
    }
}

public class ContactManager {
    static List<Contact> contacts = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void addContact() {
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Phone: ");
        String phone = sc.nextLine();
        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        contacts.add(new Contact(name, phone, email));
        System.out.println("Contact added!");
    }

    public static void searchContact() {
        System.out.print("Enter name to search: ");
        String name = sc.nextLine();
        for (Contact c : contacts) {
            if (c.name.equalsIgnoreCase(name)) {
                System.out.println("Found: " + c);
                return;
            }
        }
        System.out.println("Not found!");
    }

    public static void deleteContact() {
        System.out.print("Enter name to delete: ");
        String name = sc.nextLine();
        contacts.removeIf(c -> c.name.equalsIgnoreCase(name));
        System.out.println("Deleted (if existed).");
    }

    public static void showContacts() {
        Collections.sort(contacts);
        for (Contact c : contacts) {
            System.out.println(c);
        }
    }

    public static void saveContacts() {
        try (PrintWriter pw = new PrintWriter(new FileWriter("contacts.csv"))) {
            pw.println("Name,Phone,Email");
            for (Contact c : contacts) {
                pw.println(c.name + "," + c.phone + "," + c.email);
            }
            System.out.println("Contacts saved to contacts.csv");
        } catch (IOException e) {
            System.out.println("Error saving file.");
        }
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n1. Add\n2. Search\n3. Delete\n4. Show All\n5. Save\n6. Exit");
            int ch = Integer.parseInt(sc.nextLine());
            switch (ch) {
                case 1 -> addContact();
                case 2 -> searchContact();
                case 3 -> deleteContact();
                case 4 -> showContacts();
                case 5 -> saveContacts();
                case 6 -> { return; }
                default -> System.out.println("Invalid choice!");
            }
        }
    }
}
