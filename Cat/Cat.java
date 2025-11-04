// package Cat;

import java.io.*;

public class Cat {
    public static void cat(String[] args) throws IOException {
        for (String f : args) {
            FileInputStream file = new FileInputStream(f);
            int st;

            byte[] data = new byte[1024];

            while ((st = file.read(data)) != -1)
                System.out.write(data, 0, st);

            file.close();
        }
    }
}