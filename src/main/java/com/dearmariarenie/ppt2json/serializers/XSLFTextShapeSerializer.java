package com.dearmariarenie.ppt2json.serializers;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.ser.std.StdSerializer;
import java.io.IOException;
import org.apache.poi.xslf.usermodel.XSLFTextShape;

public class XSLFTextShapeSerializer extends StdSerializer<XSLFTextShape>
{
    public XSLFTextShapeSerializer()
    {
        this(null);
    }

    public XSLFTextShapeSerializer(Class<XSLFTextShape> t)
    {
        super(t);
    }

    @Override
    public void serialize(
        XSLFTextShape slide,
        JsonGenerator jgen,
        SerializerProvider provider
    ) throws IOException
    {
        jgen.writeString(slide.getText());
    }
}
