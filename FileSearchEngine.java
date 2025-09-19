import java.io.*;
import java.util.*;

public class FileSearchEngine {
    public static void searchInFile(File file, String keyword) {
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            int lineNo = 1;
            while ((line = br.readLine()) != null) {
                if (line.toLowerCase().contains(keyword.toLowerCase())) {
                    System.out.println("Found in " + file.getName() + " (Line " + lineNo + "): " + line);
                }
                lineNo++;
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + file.getName());
        }
    }

    public static void searchDirectory(File dir, String keyword) {
        File[] files = dir.listFiles();
        if (files == null) return;
        for (File f : files) {
            if (f.isDirectory()) {
                searchDirectory(f, keyword);
            } else if (f.getName().endsWith(".txt")) {
                searchInFile(f, keyword);
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter directory path: ");
        String path = sc.nextLine();
        System.out.print("Enter keyword: ");
        String keyword = sc.nextLine();

        File dir = new File(path);
        if (dir.exists() && dir.isDirectory()) {
            searchDirectory(dir, keyword);
        } else {
            System.out.println("Invalid directory!");
        }
    }
}
