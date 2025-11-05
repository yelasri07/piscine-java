// package Capitalize;

import java.io.*;
import java.nio.file.*;

public class Capitalize {
    public static void capitalize(String[] args) throws IOException {
        String data = new String(Files.readAllBytes(Paths.get(args[0])));

        Boolean is_space = true;
        String cap_data = new String();
        for (int i = 0; i < data.length(); i++) {
            if (data.charAt(i) == ' ' && !is_space) {
                is_space = true;
                cap_data += data.charAt(i);
                continue;
            }

            if (is_space && data.charAt(i) != ' ') {
                is_space = false;
                cap_data += String.valueOf(data.charAt(i)).toUpperCase();
                continue;
            }

            if (!is_space) cap_data += String.valueOf(data.charAt(i)).toLowerCase();
        }

        Files.writeString(Path.of(args[1]), cap_data.strip());
    }
}