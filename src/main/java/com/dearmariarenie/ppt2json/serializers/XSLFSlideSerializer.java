package com.dearmariarenie.ppt2json.serializers;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.ser.std.StdSerializer;
import java.io.IOException;
import java.util.ArrayList;
import org.apache.poi.xslf.usermodel.XSLFConnectorShape;
import org.apache.poi.xslf.usermodel.XSLFGroupShape;
import org.apache.poi.xslf.usermodel.XSLFPictureShape;
import org.apache.poi.xslf.usermodel.XSLFShape;
import org.apache.poi.xslf.usermodel.XSLFSlide;
import org.apache.poi.xslf.usermodel.XSLFTextShape;

public class XSLFSlideSerializer extends StdSerializer<XSLFSlide>
{
    public XSLFSlideSerializer()
    {
        this(null);
    }

    public XSLFSlideSerializer(Class<XSLFSlide> t)
    {
        super(t);
    }

    @Override
    public void serialize(
        XSLFSlide slide,
        JsonGenerator jgen,
        SerializerProvider provider
    ) throws IOException
    {
        // separate child shapes by type
        var textShapes = new ArrayList<XSLFShape>();
        var imageShapes = new ArrayList<XSLFShape>();
        var connectorShapes = new ArrayList<XSLFShape>();
        var groupShapes = new ArrayList<XSLFShape>();

        for (var s : slide.getShapes())
        {
            if (s instanceof XSLFTextShape)
            {
                textShapes.add(s);
            }
            else if (s instanceof XSLFPictureShape)
            {
                imageShapes.add(s);
            }
            else if (s instanceof XSLFConnectorShape)
            {
                connectorShapes.add(s);
            }
            else if (s instanceof XSLFGroupShape)
            {
                groupShapes.add(s);
            }
        }

        jgen.writeStartObject();
        if (!textShapes.isEmpty())
        {
            jgen.writeObjectField("text", textShapes);
        }
        if (!imageShapes.isEmpty())
        {
            jgen.writeObjectField("images", imageShapes);
        }
        if (!connectorShapes.isEmpty())
        {
            jgen.writeObjectField("connectors", connectorShapes);
        }
        if (!groupShapes.isEmpty())
        {
            jgen.writeObjectField("children", groupShapes);
        }
        jgen.writeEndObject();
    }
}
