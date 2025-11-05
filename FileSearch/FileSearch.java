// package FileSearch;

import java.io.*;
import java.util.*;

public class FileSearch {
    public static String searchFile(String fileName) {
        return search(fileName, "sdfdsfsdfsf/");
    }

    static String search(String fileName, String current_dir) {
        File files = new File(current_dir);

        File[] listFiles = files.listFiles();
        if (listFiles == null) {
            return null;
        }

        for (File file:listFiles) {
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
