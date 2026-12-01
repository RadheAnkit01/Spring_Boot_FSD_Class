package org.example;


import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Main {

    //We are learning Log4J -> means logging for java.

    private static final Logger logger = LogManager.getLogger(Main.class);

    static void main() {
        //order from top to bottom -> low to high.
        logger.trace("From Trace Logger");
        logger.debug("From Debug Logger");
        logger.info("From Info Logger");
        logger.warn("From Warning Logger");
        logger.error("From Error Logger");
        logger.fatal("From Fatal Logger");
    }
}
