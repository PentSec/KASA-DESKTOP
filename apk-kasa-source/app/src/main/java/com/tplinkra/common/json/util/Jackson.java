package com.tplinkra.common.json.util;

import com.fasterxml.jackson.core.JsonFactory;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectWriter;
import java.io.File;
import java.io.IOException;
import java.io.Writer;

/* JADX INFO: loaded from: classes7.dex */
public enum Jackson {
    ;

    private static final ObjectMapper objectMapper;
    private static final ObjectWriter prettyWriter;
    private static final ObjectWriter writer;

    static {
        ObjectMapper objectMapper2 = new ObjectMapper();
        objectMapper = objectMapper2;
        objectMapper2.configure(JsonParser.Feature.ALLOW_COMMENTS, true);
        objectMapper2.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        writer = objectMapper2.writer();
        prettyWriter = objectMapper2.writerWithDefaultPrettyPrinter();
    }

    public static <T> T fromJsonString(String str, Class<T> cls) {
        if (str == null) {
            return null;
        }
        try {
            return (T) objectMapper.readValue(str, cls);
        } catch (Exception e11) {
            throw new RuntimeException("Unable to parse Json String.", e11);
        }
    }

    public static ObjectMapper getObjectMapper() {
        return objectMapper;
    }

    public static ObjectWriter getPrettywriter() {
        return prettyWriter;
    }

    public static ObjectWriter getWriter() {
        return writer;
    }

    public static JsonGenerator jsonGeneratorOf(Writer writer2) throws IOException {
        return new JsonFactory().createGenerator(writer2);
    }

    public static JsonNode jsonNodeOf(String str) {
        return (JsonNode) fromJsonString(str, JsonNode.class);
    }

    public static <T> T loadFrom(File file, Class<T> cls) throws IOException {
        try {
            return (T) objectMapper.readValue(file, cls);
        } catch (IOException e11) {
            throw e11;
        } catch (Exception e12) {
            throw new IllegalStateException(e12);
        }
    }

    public static String toJsonPrettyString(Object obj) {
        try {
            return prettyWriter.writeValueAsString(obj);
        } catch (Exception e11) {
            throw new IllegalStateException(e11);
        }
    }

    public static String toJsonString(Object obj) {
        try {
            return writer.writeValueAsString(obj);
        } catch (Exception e11) {
            throw new IllegalStateException(e11);
        }
    }
}
