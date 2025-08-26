package com.dearmariarenie.ppt2json;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import org.apache.poi.xslf.usermodel.XSLFConnectorShape;
import org.apache.poi.xslf.usermodel.XSLFGroupShape;
import org.apache.poi.xslf.usermodel.XSLFPictureShape;
import org.apache.poi.xslf.usermodel.XSLFSlide;
import org.apache.poi.xslf.usermodel.XSLFTextShape;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Slide
{
    private static final Logger logger = LoggerFactory.getLogger(Slide.class);

    @JsonProperty
    private List<String> text = new ArrayList<>();
    @JsonProperty
    private List<String> images = new ArrayList<>();
    @JsonProperty
    private List<Shape> children = new ArrayList<>();

    public Slide()
    {
    }

    public Slide(XSLFSlide slide)
    {
        for (var shape : slide.getShapes())
        {
            if (shape instanceof XSLFTextShape testInput)
            {
                text.add(testInput.getText());
            }
            else if (shape instanceof XSLFPictureShape picInput)
            {
                images.add(
                    Base64.getEncoder().encodeToString(
                        picInput.getPictureData().getData()
                    )
                );
            }
            else if(shape instanceof XSLFGroupShape groupInput)
            {
                for (var childInput : groupInput.getShapes())
                {
                    children.add(new Shape(childInput));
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
}
