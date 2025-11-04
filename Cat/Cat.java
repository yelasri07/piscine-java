// package Cat;

import java.io.*;

public class Cat {
    public static void cat(String[] args) throws IOException {
        for (String f : args) {
            BufferedReader file = new BufferedReader(new FileReader(f));
            int st;

            while ((st = file.read()) != -1)
                System.out.print((char) st);

            file.close();
        }
    }
}