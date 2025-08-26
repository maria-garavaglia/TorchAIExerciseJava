package com.dearmariarenie.ppt2json.serializers;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.ser.std.StdSerializer;
import java.io.IOException;
import java.util.Base64;
import org.apache.poi.xslf.usermodel.XSLFPictureShape;

/**
 * Converts an Apache POI XSLFPictureShape to JSON
 */
public class XSLFPictureShapeSerializer extends StdSerializer<XSLFPictureShape>
{
    public XSLFPictureShapeSerializer()
    {
        this(null);
    }

    public XSLFPictureShapeSerializer(Class<XSLFPictureShape> t)
    {
        super(t);
    }

    @Override
    public void serialize(
        XSLFPictureShape pictureShape,
        JsonGenerator jgen,
        SerializerProvider provider
    ) throws IOException
    {
        jgen.writeString(Base64.getEncoder().encodeToString(pictureShape.getPictureData().getData()));
    }
}
