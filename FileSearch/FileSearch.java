// package FileSearch;

import java.io.*;
import java.util.*;

public class FileSearch {
    public static String searchFile(String fileName) {
        return search(fileName, "FileSearch/");
    }

    static String search(String fileName, String current_dir) {
        File files = new File(current_dir);

        for (File file:files.listFiles()) {

            String f = getLastName(String.valueOf(file));

            if (!file.isDirectory()) {
                if (f.equals(fileName)) {
                    return String.valueOf(file);
                }
                continue;
            }

            String dir = search(fileName, String.valueOf(file));
            if (dir != null && dir.endsWith(fileName)) {
                return dir;
            }
        }

        return null;
    }

    static String getLastName(String file) {
        String[] file_arr = file.split("\\/");

        return file_arr.length > 0 ? file_arr[file_arr.length - 1] : null;
    }
}
