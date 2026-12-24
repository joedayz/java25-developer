package org.example.excepciones;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.NoSuchFileException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Excepciones {
    private static final Logger logger = Logger.getLogger(Excepciones.class.getName());
    private static String value;

    public static int divide(int x, int y) {
        if (y == 0) {
            throw new ArithmeticException("Error: " + x + "/" + y);
        }
        return x / y;
    }

    public static void openFile(String fileName) throws IOException {
        if (fileName == null) {
            throw new NoSuchFileException("Filename must be set");
        }
    }

    static String readFirstLine(String path) throws ProductException {
        BufferedReader in = null;
        try {
            in = new BufferedReader(new FileReader(path));
            return in.readLine();
        } catch ( FileNotFoundException ex) {
            logger.log(Level.SEVERE, "Error opening file", ex);
            return null;
        } catch ( IOException ex) {
            logger.log(Level.SEVERE, "Error reading file", ex);
            throw new ProductException("Failed to read text", ex);
        } finally {
            if (in != null) {
                try {
                    in.close();
                } catch (IOException ex) {
                    logger.log(Level.SEVERE, "Error closing file", ex);
                }
            }
        }
    }

    static void main()  {


        try {
            openFile(null);
        } catch (IOException e) {
            System.out.println("checked: " + e);
        }

        try {
            System.out.println("readFirstLine: " + readFirstLine("no-existe.txt"));
        } catch (ProductException e) {
            System.out.println("checked: " + e);
        }

        try {
            System.out.println(value.indexOf("a"));
        } catch (NullPointerException e) {
            System.out.println("helpful NPE: " + e.getMessage());
        }

        try {
            Integer.parseInt("diez");
        } catch (NumberFormatException _) {
            System.out.println("catch sin nombre (Java 22+)");
        }

        try {
            System.out.println(divide(5, 0));
        } catch (ArithmeticException e) {
            System.out.println("checked: " + e);
        }
    }
}
