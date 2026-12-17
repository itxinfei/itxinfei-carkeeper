package com.itxinfei.common.jackson;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.itxinfei.utils.common.IdsUtils;

import java.io.IOException;

public class ConfusionSerializer extends JsonSerializer<Object> {

    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(ConfusionSerializer.class);

    @Override
    public  void serialize(Object value, JsonGenerator jsonGenerator, SerializerProvider serializers) throws IOException {
        try {
            if (value != null) {
                jsonGenerator.writeString(value.toString());
                return;
            }
        }catch (Exception e){
            log.error("混淆序列化失败", e);
        }
        serializers.defaultSerializeValue(value, jsonGenerator);
    }
}
