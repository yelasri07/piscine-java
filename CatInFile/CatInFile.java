// package CatInFile;

import java.io.*;

public class CatInFile {
    public static void cat(String[] args) throws IOException {
        for (String f:args) {
            FileOutputStream file = new FileOutputStream(f);

            byte[] data = new byte[1024];

            int c;
            while ((c = System.in.read(data)) != -1) {
                file.write(data, 0, c);
            }

            file.close();
        }
    }
}