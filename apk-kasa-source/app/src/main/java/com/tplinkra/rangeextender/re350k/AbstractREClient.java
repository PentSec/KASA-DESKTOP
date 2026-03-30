package com.tplinkra.rangeextender.re350k;

import com.tplinkra.common.exceptions.IOTRuntimeException;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.iot.ErrorConstants;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.device.DeviceClient;
import com.tplinkra.network.xml.soap.SOAPMessage;
import java.io.StringWriter;
import java.util.logging.Level;
import org.simpleframework.xml.Serializer;
import org.simpleframework.xml.convert.AnnotationStrategy;
import org.simpleframework.xml.core.Persister;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractREClient implements DeviceClient<RangeExtenderResponse> {
    private static final SDKLogger logger = SDKLogger.w(AbstractREClient.class.getName());
    private static Serializer serializer = new Persister(new AnnotationStrategy());
    protected IOTContext iotContext;
    protected IOTRequest iotRequest;
    protected Object request;
    protected Class responseClz;
    protected String soapAction;

    public AbstractREClient(IOTRequest iOTRequest, String str, Object obj, Class cls) {
        this.iotContext = null;
        this.request = null;
        this.iotRequest = iOTRequest;
        this.iotContext = iOTRequest.getIotContext();
        this.request = obj;
        this.soapAction = str;
        this.responseClz = cls;
    }

    protected String marshall(Object obj) {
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

    protected Object unmarshall(String str) {
        if (str == null) {
            return null;
        }
        try {
            String strB = SOAPMessage.b(str);
            if (strB == null) {
                return null;
            }
            return serializer.read(this.responseClz, strB);
        } catch (Exception e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            throw new IOTRuntimeException(Integer.valueOf(ErrorConstants.IOT_DESERIALIZATION_EXCEPTION), e11.getMessage(), e11);
        }
    }

    @Override // java.util.concurrent.Callable
    public RangeExtenderResponse call() {
        return send();
    }
}
