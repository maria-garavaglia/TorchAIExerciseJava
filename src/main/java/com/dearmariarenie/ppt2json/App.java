package com.dearmariarenie.ppt2json;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import org.apache.poi.xslf.usermodel.XMLSlideShow;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Entry point for the application.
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

        var filename = args[0];
        var inputFile = new File(filename);
        logger.info("Loading file {}", filename);

        // make sure the file exists, is not a directory, and is a powerpoint file
        if (!inputFile.exists())
        {
            throw new RuntimeException("Input file does not exist");
        }
        if (!inputFile.isFile())
        {
            throw new RuntimeException("Input file is a directory");
        }
        if (!filename.endsWith(".pptx"))
        {
            throw new RuntimeException("Input file is not a supported format, use .pptx");
        }

        // Load the powerpoint, then serialize it to JSON
        try (var slideshow = new XMLSlideShow(new FileInputStream(inputFile)))
        {
            // TODO allow for writing directly to file
            logger.info("\n{}", ObjectMapperFactory.create().writeValueAsString(slideshow));
        }
        catch(IOException e)
        {
            throw new RuntimeException("Failed to read input file", e);
        }
    }
}
