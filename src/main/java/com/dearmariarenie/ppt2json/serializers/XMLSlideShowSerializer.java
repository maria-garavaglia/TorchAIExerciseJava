package com.dearmariarenie.ppt2json.serializers;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.ser.std.StdSerializer;
import java.io.IOException;
import org.apache.poi.xslf.usermodel.XMLSlideShow;

public class XMLSlideShowSerializer extends StdSerializer<XMLSlideShow>
{
    public XMLSlideShowSerializer()
    {
        this(null);
    }

    public XMLSlideShowSerializer(Class<XMLSlideShow> t)
    {
        super(t);
    }

    @Override
    public void serialize(
        XMLSlideShow xss,
        JsonGenerator jgen,
        SerializerProvider provider
    ) throws IOException
    {
        jgen.writeStartObject();
        jgen.writeObjectField("slides", xss.getSlides());
        jgen.writeEndObject();
    }
}
