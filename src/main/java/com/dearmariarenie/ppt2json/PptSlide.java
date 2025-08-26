package com.dearmariarenie.ppt2json;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.poi.sl.usermodel.PlaceableShape;
import org.apache.poi.xslf.usermodel.XSLFConnectorShape;
import org.apache.poi.xslf.usermodel.XSLFPictureShape;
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
    private Map<String, String> images = new HashMap<>();

    public PptSlide()
    {
    }

    public void load(XSLFSlide slide)
    {
        for (var shape : slide.getShapes())
        {

            if (shape instanceof XSLFTextShape textShape)
            {
                logger.info("Found XSLFTextShape {}", shape.getShapeName());
                logger.info("Adding text: {}", textShape.getText());
                text.add(textShape.getText());
            }
            else if (shape instanceof XSLFPictureShape picShape)
            {
                logger.info("Found XSLFPictureShape {}", shape.getShapeName());
                images.put(
                    picShape.getName(),
                    Base64.getEncoder().encodeToString(picShape.getPictureData().getData())
                );
            }
            else if (shape instanceof XSLFConnectorShape)
            {
                logger.info("Found XSLFConnectorShape {}", shape.getShapeName());
            }
            else
            {
                logger.warn("Found Unknown Shape {}", shape.getShapeName());
            }
        }
    }
}
