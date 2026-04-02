package com.boledi;

import java.io.FileWriter;
import java.io.IOException;

public class FileWriterDemo {
    public static void main(String[] args) throws IOException {
        FileWriter fileWriter = new FileWriter("abc.txt");
        fileWriter.write("ABC");
        fileWriter.flush();
        fileWriter.close();
    }
}
