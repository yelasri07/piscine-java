// package FileSearch;

import java.io.*;
import java.util.*;

public class FileSearch {
    public static String searchFile(String fileName) {
        File f = new File("/Documents");

        System.out.println(Arrays.toString(f.listFiles()));

        return "";
    }
}