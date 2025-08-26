package com.dearmariarenie.ppt2json.serializers;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.ser.std.StdSerializer;
import java.io.IOException;
import org.apache.poi.xslf.usermodel.XSLFConnectorShape;

/**
 * Converts an Apache POI XSLFConnectorShape to JSON
 */
public class XSLFConnectorShapeSerializer extends StdSerializer<XSLFConnectorShape>
{
    public XSLFConnectorShapeSerializer()
    {
        this(null);
    }

    public XSLFConnectorShapeSerializer(Class<XSLFConnectorShape> t)
    {
        super(t);
    }

    @Override
    public void serialize(
        XSLFConnectorShape slide,
        JsonGenerator jgen,
        SerializerProvider provider
    ) throws IOException
    {
        // TODO extract more than just the name
        jgen.writeString(slide.getShapeName());
    }
}
