package com.dearmariarenie.ppt2json;

import com.fasterxml.jackson.core.JsonProcessingException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Hello world!
 *
 */
public class App
{
    private static final Logger logger = LoggerFactory.getLogger(App.class);

    public static void main(String[] args)
    {
        // TODO use argument parsing library instead
        if (args.length == 0)
        {
            logger.error("No input file given");
            System.exit(1);
        }

        logger.info("Loading file {}", args[0]);

        var ppt = new PptSlideshow(args[0]);
        try
        {
            logger.info("\n{}", ppt.toJsonString());
        }
        catch(JsonProcessingException e)
        {
            logger.error("Could not convert powerpoint to JSON", e);
        }
    }
}
