package org.example.logging;

import java.util.logging.Level;
import java.util.logging.Logger;

public class PlatformLogging {

    private static final Logger logger = Logger.getLogger(PlatformLogging.class.getName());

    public static void main(String[] args) {
        try {
            Integer.parseInt("abc");
        } catch (NumberFormatException e) {
            logger.log(Level.SEVERE, "Your error message", e);
        }

        logger.log(Level.INFO, "Your message");
        logger.log(Level.INFO, "Product {0} has been selected", 101);
    }

}
