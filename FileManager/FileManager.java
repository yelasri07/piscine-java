// package FileManager;

import java.io.*;
import java.nio.file.*;

public class FileManager {
    public static void createFile(String fileName, String content) throws IOException {
        Files.writeString(Path.of(fileName), content);
    }
    public static String getContentFile(String fileName) throws IOException {
        return new String(Files.readAllBytes(Paths.get(fileName)));
    }
    public static void deleteFile(String fileName) {
        File file = new File(fileName);
        file.delete();
    }
}