package org.example.logging;

import java.util.logging.Level;
import java.util.logging.Logger;

public class Test {

    private static final Logger logger = Logger.getLogger(Test.class.getName());

    static void main() {
        int id = 101;
        try {
            Integer.parseInt("abc");
        } catch (NumberFormatException e) {
            logger.log(Level.SEVERE, "Your error message", e);
        }
        logger.log(Level.INFO, "Your message");
        logger.info("Your message");

        logger.setLevel(Level.INFO);
        if (logger.isLoggable(Level.FINE)) {
            logger.log(Level.FINE, "Product " + id + " has been selected");
        }
        logger.log(Level.FINE, "Product {0} has been selected", id);
        logger.fine(() -> "Product " + id + " has been selected");
    }
}
