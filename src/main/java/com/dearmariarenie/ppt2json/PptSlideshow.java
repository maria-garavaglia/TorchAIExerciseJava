package com.dearmariarenie.ppt2json;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.poi.xslf.usermodel.XMLSlideShow;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PptSlideshow
{
    private static final Logger logger = LoggerFactory.getLogger(PptSlideshow.class);

    @JsonProperty
    List<PptSlide> slides = new ArrayList<>();

    public PptSlideshow(String filename)
    {
        var inputFile = new File(filename);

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

        try (var slideshow = new XMLSlideShow(new FileInputStream(inputFile)))
        {
            loadFromFile(slideshow);
        }
        catch(IOException e)
        {
            throw new RuntimeException("Failed to read input file", e);
        }
    }

    private void loadFromFile(XMLSlideShow ppt)
    {
        for (var slide : ppt.getSlides())
        {
            var newSlide = new PptSlide();
            newSlide.load(slide);
            slides.add(newSlide);
        }
    }

    public String toJsonString() throws JsonProcessingException
    {
        return new ObjectMapper()
            .enable(SerializationFeature.INDENT_OUTPUT)
            .writeValueAsString(this)
        ;
    }
}
