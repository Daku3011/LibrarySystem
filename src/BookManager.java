import java.io.*;
import java.util.*;

public class BookManager {

    private static final String BOOKS_FILE = "src/data/books.txt";
    private static final String ISSUED_FILE = "src/data/issued.txt";


    public static String searchBook(String id) {
        try {
            List<String> books = readAll(BOOKS_FILE);

            for (String b : books) {
                if (b.startsWith(id + ",")) return b;
            }
        } catch (Exception ignored) {}

        return null;
    }

    public static boolean issueBook(String id, String username) {
        try {
            List<String> books = readAll(BOOKS_FILE);

            for (String b : books) {
                if (b.startsWith(id + ",")) {

                    FileWriter fw = new FileWriter(ISSUED_FILE, true);
                    fw.write(id + "," + username + "\n");
                    fw.close();

                    return true;
                }
            }
        } catch (Exception ignored) {}

        return false;
    }

    public static boolean returnBook(String id) {
        try {
            List<String> issued = readAll(ISSUED_FILE);
            List<String> newList = new ArrayList<>();

            boolean found = false;

            for (String b : issued) {
                if (b.startsWith(id + ",")) {
                    found = true;
                } else {
                    newList.add(b);
                }
            }

            FileWriter fw = new FileWriter(ISSUED_FILE);
            for (String n : newList) fw.write(n + "\n");
            fw.close();

            return found;

        } catch (Exception ignored) {}

        return false;
    }

    private static List<String> readAll(String path) throws Exception {
        File f = new File(path);
        if (!f.exists()) return new ArrayList<>();

        return java.nio.file.Files.readAllLines(f.toPath());
    }
}
