package com.dearmariarenie.ppt2json;

import com.dearmariarenie.ppt2json.serializers.XMLSlideShowSerializer;
import com.dearmariarenie.ppt2json.serializers.XSLFConnectorShapeSerializer;
import com.dearmariarenie.ppt2json.serializers.XSLFGroupShapeSerializer;
import com.dearmariarenie.ppt2json.serializers.XSLFPictureShapeSerializer;
import com.dearmariarenie.ppt2json.serializers.XSLFSlideSerializer;
import com.dearmariarenie.ppt2json.serializers.XSLFTextShapeSerializer;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.module.SimpleModule;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import org.apache.poi.xslf.usermodel.XMLSlideShow;
import org.apache.poi.xslf.usermodel.XSLFConnectorShape;
import org.apache.poi.xslf.usermodel.XSLFGroupShape;
import org.apache.poi.xslf.usermodel.XSLFPictureShape;
import org.apache.poi.xslf.usermodel.XSLFSlide;
import org.apache.poi.xslf.usermodel.XSLFTextShape;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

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
            var serialized = new ObjectMapper()
                .enable(SerializationFeature.INDENT_OUTPUT)
                .registerModule(new SimpleModule()
                    .addSerializer(XMLSlideShow.class      , new XMLSlideShowSerializer())
                    .addSerializer(XSLFSlide.class         , new XSLFSlideSerializer())
                    .addSerializer(XSLFTextShape.class     , new XSLFTextShapeSerializer())
                    .addSerializer(XSLFPictureShape.class  , new XSLFPictureShapeSerializer())
                    .addSerializer(XSLFGroupShape.class    , new XSLFGroupShapeSerializer())
                    .addSerializer(XSLFConnectorShape.class, new XSLFConnectorShapeSerializer())
                )
                .writeValueAsString(slideshow)
            ;
            logger.info("\n{}", serialized);
        }
        catch(IOException e)
        {
            throw new RuntimeException("Failed to read input file", e);
        }
    }
}
