package com.dearmariarenie.ppt2json;

import com.dearmariarenie.ppt2json.serializers.XMLSlideShowSerializer;
import com.dearmariarenie.ppt2json.serializers.XSLFConnectorShapeSerializer;
import com.dearmariarenie.ppt2json.serializers.XSLFGroupShapeSerializer;
import com.dearmariarenie.ppt2json.serializers.XSLFPictureShapeSerializer;
import com.dearmariarenie.ppt2json.serializers.XSLFSlideSerializer;
import com.dearmariarenie.ppt2json.serializers.XSLFTextShapeSerializer;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.module.SimpleModule;
import org.apache.poi.xslf.usermodel.XMLSlideShow;
import org.apache.poi.xslf.usermodel.XSLFConnectorShape;
import org.apache.poi.xslf.usermodel.XSLFGroupShape;
import org.apache.poi.xslf.usermodel.XSLFPictureShape;
import org.apache.poi.xslf.usermodel.XSLFSlide;
import org.apache.poi.xslf.usermodel.XSLFTextShape;

/**
 *
 */
public class ObjectMapperFactory
{
    public static ObjectMapper create()
    {
        return new ObjectMapper()
            .enable(SerializationFeature.INDENT_OUTPUT)
            .registerModule(new SimpleModule()
                .addSerializer(XMLSlideShow.class      , new XMLSlideShowSerializer())
                .addSerializer(XSLFSlide.class         , new XSLFSlideSerializer())
                .addSerializer(XSLFTextShape.class     , new XSLFTextShapeSerializer())
                .addSerializer(XSLFPictureShape.class  , new XSLFPictureShapeSerializer())
                .addSerializer(XSLFGroupShape.class    , new XSLFGroupShapeSerializer())
                .addSerializer(XSLFConnectorShape.class, new XSLFConnectorShapeSerializer())
            )
        ;
    }
}
