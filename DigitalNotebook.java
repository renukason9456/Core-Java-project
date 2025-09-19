import java.io.*;
import java.util.*;

// Serializable Note class
class Note implements Serializable {
    private static final long serialVersionUID = 1L;
    private String title;
    private String content;

    public Note(String title, String content) {
        this.title = title;
        this.content = content;
    }

    public String getTitle() { return title; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    @Override
    public String toString() {
        return "Title: " + title + "\nContent: " + content;
    }
}

public class DigitalNotebook {
    private static final String FILE_NAME = "notes.dat";
    private List<Note> notes;

    public DigitalNotebook() {
        notes = loadNotes();
    }

    // Create new note
    public void addNote(String title, String content) {
        notes.add(new Note(title, content));
        saveNotes();
        System.out.println("✅ Note added successfully!");
    }

    // Search notes by keyword
    public void searchNotes(String keyword) {
        boolean found = false;
        for (Note n : notes) {
            if (n.getTitle().toLowerCase().contains(keyword.toLowerCase()) ||
                    n.getContent().toLowerCase().contains(keyword.toLowerCase())) {
                System.out.println("\n--- Found Note ---");
                System.out.println(n);
                found = true;
            }
        }
        if (!found) {
            System.out.println("❌ No notes found with keyword: " + keyword);
        }
    }

    // Update note by title
    public void updateNote(String title, String newContent) {
        for (Note n : notes) {
            if (n.getTitle().equalsIgnoreCase(title)) {
                n.setContent(newContent);
                saveNotes();
                System.out.println("✏️ Note updated successfully!");
                return;
            }
        }
        System.out.println("❌ Note with title '" + title + "' not found!");
    }

    // Delete note by title
    public void deleteNote(String title) {
        Iterator<Note> it = notes.iterator();
        while (it.hasNext()) {
            Note n = it.next();
            if (n.getTitle().equalsIgnoreCase(title)) {
                it.remove();
                saveNotes();
                System.out.println("🗑️ Note deleted successfully!");
                return;
            }
        }
        System.out.println("❌ Note with title '" + title + "' not found!");
    }

    // Show all notes
    public void showAllNotes() {
        if (notes.isEmpty()) {
            System.out.println("📂 Notebook is empty!");
            return;
        }
        System.out.println("\n=== All Notes ===");
        for (Note n : notes) {
            System.out.println(n);
            System.out.println("-------------------");
        }
    }

    // Save notes to file (serialization)
    private void saveNotes() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(notes);
        } catch (IOException e) {
            System.out.println("Error saving notes: " + e.getMessage());
        }
    }

    // Load notes from file (deserialization)
    @SuppressWarnings("unchecked")
    private List<Note> loadNotes() {
        File f = new File(FILE_NAME);
        if (!f.exists()) return new ArrayList<>();
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            return (List<Note>) ois.readObject();
        } catch (Exception e) {
            System.out.println("Error loading notes. Starting fresh.");
            return new ArrayList<>();
        }
    }

    // Main method with menu
    public static void main(String[] args) {
        DigitalNotebook notebook = new DigitalNotebook();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== Digital Notebook =====");
            System.out.println("1. Add Note");
            System.out.println("2. Search Note");
            System.out.println("3. Update Note");
            System.out.println("4. Delete Note");
            System.out.println("5. Show All Notes");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter content: ");
                    String content = sc.nextLine();
                    notebook.addNote(title, content);
                }
                case 2 -> {
                    System.out.print("Enter keyword to search: ");
                    String keyword = sc.nextLine();
                    notebook.searchNotes(keyword);
                }
                case 3 -> {
                    System.out.print("Enter title of note to update: ");
                    String title = sc.nextLine();
                    System.out.print("Enter new content: ");
                    String content = sc.nextLine();
                    notebook.updateNote(title, content);
                }
                case 4 -> {
                    System.out.print("Enter title of note to delete: ");
                    String title = sc.nextLine();
                    notebook.deleteNote(title);
                }
                case 5 -> notebook.showAllNotes();
                case 6 -> {
                    System.out.println("💾 Exiting... Notes saved!");
                    return;
                }
                default -> System.out.println("❌ Invalid choice!");
            }
        }
    }
}
