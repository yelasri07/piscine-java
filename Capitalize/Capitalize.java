package Capitalize;

import java.io.*;

public class Capitalize {
    public static void capitalize(String[] args) throws IOException {
        FileInputStream input = new FileInputStream(args[0]);
        FileOutputStream output = new FileOutputStream(args[1]);

        byte[] data = new byte[1024];
        int b;

        while ((b = input.read(data)) != -1) {
            output.write(data, 0, b);
        }

        input.close();
        output.close();
    }
}