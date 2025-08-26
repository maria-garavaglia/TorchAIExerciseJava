package com.dearmariarenie.ppt2json;

import java.io.File;
import java.io.IOException;
import org.apache.poi.sl.usermodel.SlideShowFactory;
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

        var filename = args[0];
        var inputFile = new File(filename);

        // make sure the file exists, is not a directory, and is a powerpoint file
        if (!inputFile.exists())
        {
            logger.error("Input file does not exist");
            System.exit(1);
        }
        if (!inputFile.isFile())
        {
            logger.error("Input file is a directory");
            System.exit(1);
        }
        if (!filename.endsWith(".ppt") && !filename.endsWith(".pptx"))
        {
            logger.error("Input file is not a supported format, use .ppt or .pptx");
            System.exit(1);
        }

        try (var slideshow = SlideShowFactory.create(inputFile))
        {
            logger.info(slideshow.toString());
        }
        catch(IOException e)
        {
            logger.error("Failed to read input file", e);
            System.exit(1);
        }
    }
}
