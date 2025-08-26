package com.dearmariarenie.ppt2json;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.poi.xslf.usermodel.XSLFPictureShape;
import org.apache.poi.xslf.usermodel.XSLFSlide;
import org.apache.poi.xslf.usermodel.XSLFTextShape;

public class PptSlide
{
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
            if (shape instanceof XSLFTextShape)
            {
                var textShape = (XSLFTextShape)shape;
                text.add(textShape.getText());
            }
            else if (shape instanceof XSLFPictureShape)
            {
                var picShape = (XSLFPictureShape)shape;
                images.put(picShape.getName(), new String(picShape.getPictureData().getData()));
            }
        }
    }
}
