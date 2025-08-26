package com.dearmariarenie.ppt2json;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import org.apache.poi.xslf.usermodel.XSLFConnectorShape;
import org.apache.poi.xslf.usermodel.XSLFGroupShape;
import org.apache.poi.xslf.usermodel.XSLFPictureShape;
import org.apache.poi.xslf.usermodel.XSLFShape;
import org.apache.poi.xslf.usermodel.XSLFSlide;
import org.apache.poi.xslf.usermodel.XSLFTextShape;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PptSlide
{
    private static final Logger logger = LoggerFactory.getLogger(PptSlide.class);

    @JsonProperty
    private List<String> text = new ArrayList<>();
    @JsonProperty
    private List<String> images = new ArrayList<>();
    @JsonProperty
    private List<PptSlide> groups = new ArrayList<>();

    public PptSlide()
    {
    }

    public void load(XSLFSlide slide)
    {
        for (var shape : slide.getShapes())
        {
            addShape(shape);
        }
    }

    public void addShape(XSLFShape shape)
    {
        if (shape instanceof XSLFTextShape textShape)
        {
            text.add(textShape.getText());
        }
        else if (shape instanceof XSLFPictureShape picShape)
        {
            images.add(
                Base64.getEncoder().encodeToString(picShape.getPictureData().getData())
            );
        }
        else if(shape instanceof XSLFGroupShape grpShape)
        {
            for (var child : grpShape.getShapes())
            {
                var newGroup = new PptSlide();
                newGroup.addShape(child);
                groups.add(newGroup);
            }
        }
        else if (shape instanceof XSLFConnectorShape)
        {
            // TODO account for lines
            logger.info("Found XSLFConnectorShape {}", shape.getShapeName());
        }
        else
        {
            logger.warn("Found Unknown Shape {}", shape.getShapeName());
        }
    }
}
