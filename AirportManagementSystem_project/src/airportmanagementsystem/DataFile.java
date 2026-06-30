package airportmanagementsystem;

import java.io.*;
import java.util.*;

public class DataFile {
    private static File dataFolder() {
        File current = new File(System.getProperty("user.dir"), "data");
        File parent = new File(System.getProperty("user.dir"), "../data");
        if (current.exists()) return current;
        if (parent.exists()) return parent;
        current.mkdirs();
        return current;
    }

    public static List<String> readLines(String filename) {
        List<String> lines = new ArrayList<String>();
        File file = new File(dataFolder(), filename);
        if (!file.exists()) return lines;
        BufferedReader reader = null;
        try {
            reader = new BufferedReader(new FileReader(file));
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) lines.add(line.trim());
            }
        } catch (IOException e) {
            System.out.println("Could not read " + filename + ": " + e.getMessage());
        } finally {
            try { if (reader != null) reader.close(); } catch (IOException ignored) {}
        }
        return lines;
    }

    public static void writeLines(String filename, List<String> lines) {
        File folder = dataFolder();
        if (!folder.exists()) folder.mkdirs();
        PrintWriter writer = null;
        try {
            writer = new PrintWriter(new FileWriter(new File(folder, filename)));
            for (String line : lines) writer.println(line);
        } catch (IOException e) {
            System.out.println("Could not write " + filename + ": " + e.getMessage());
        } finally {
            if (writer != null) writer.close();
        }
    }
}
