// package Cat;

import java.io.*;

public class Cat {
    public static void cat(String[] args) throws IOException {
        for (String f : args) {
            BufferedReader file = new BufferedReader(new FileReader(f));
            String st;

            while ((st = file.readLine()) != null)
                System.out.print(st + "\n");

            file.close();
        }
    }
}