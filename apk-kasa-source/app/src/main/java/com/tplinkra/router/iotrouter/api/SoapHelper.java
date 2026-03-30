package com.tplinkra.router.iotrouter.api;

import com.tplinkra.common.exceptions.IOTRuntimeException;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.iot.ErrorConstants;
import com.tplinkra.network.xml.soap.SOAPMessage;
import java.io.StringWriter;
import java.util.logging.Level;
import org.simpleframework.xml.Serializer;
import org.simpleframework.xml.convert.AnnotationStrategy;
import org.simpleframework.xml.core.Persister;

/* JADX INFO: loaded from: classes7.dex */
public class SoapHelper {
    private static final SDKLogger logger = SDKLogger.v(SoapHelper.class);
    private static Serializer serializer = new Persister(new AnnotationStrategy());

    public static String marshall(Object obj) {
        if (obj == null) {
            return null;
        }
        try {
            StringWriter stringWriter = new StringWriter();
            serializer.write(obj, stringWriter);
            return SOAPMessage.a(stringWriter.toString());
        } catch (Exception e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            throw new IOTRuntimeException(Integer.valueOf(ErrorConstants.IOT_SERIALIZATION_EXCEPTION), e11.getMessage(), e11);
        }
    }

    public static Object unmarshall(String str, Class cls) {
        if (str == null) {
            return null;
        }
        try {
            String strB = SOAPMessage.b(str);
            if (strB == null) {
                return null;
            }
            return serializer.read(cls, strB);
        } catch (Exception e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            throw new IOTRuntimeException(Integer.valueOf(ErrorConstants.IOT_DESERIALIZATION_EXCEPTION), e11.getMessage(), e11);
        }
    }
}
