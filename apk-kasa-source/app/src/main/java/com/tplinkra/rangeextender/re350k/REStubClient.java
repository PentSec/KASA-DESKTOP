package com.tplinkra.rangeextender.re350k;

import ch0.c;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.config.Configuration;
import com.tplinkra.iot.config.StubType;
import com.tplinkra.iot.config.Test;
import com.tplinkra.iot.util.IOTUtils;
import com.tplinkra.network.transport.http.HttpClient;
import java.io.File;
import java.io.IOException;
import java.util.logging.Level;
import org.eclipse.paho.client.mqttv3.MqttTopic;

/* JADX INFO: loaded from: classes7.dex */
public class REStubClient extends AbstractREClient {
    private static final SDKLogger logger = SDKLogger.w(REStubClient.class.getName());

    public REStubClient(IOTRequest iOTRequest, String str, Object obj, Class cls) {
        super(iOTRequest, str, obj, cls);
    }

    private String getSOAPResponse() throws IOException {
        return c.r(new File(Configuration.getConfig().getTest().getStubLocation() + getStubLocation()));
    }

    private String getStubLocation() throws IOException {
        StringBuilder sb2 = new StringBuilder();
        String str = this.soapAction;
        sb2.append(str.substring(str.lastIndexOf(MqttTopic.TOPIC_LEVEL_SEPARATOR)));
        sb2.append(".xml");
        return "/stubs/rangeextender/re350k" + sb2.toString();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.tplinkra.iot.device.DeviceClient
    public RangeExtenderResponse send() {
        RangeExtenderResponse rangeExtenderResponse;
        try {
            String strMarshall = marshall(this.request);
            SDKLogger sDKLogger = logger;
            sDKLogger.info("Request: " + strMarshall);
            Test test = Configuration.getConfig().getTest();
            if (test.getStubType() == StubType.local) {
                String sOAPResponse = getSOAPResponse();
                sDKLogger.info("Stub Response: " + sOAPResponse);
                rangeExtenderResponse = new RangeExtenderResponse(strMarshall, sOAPResponse, null, unmarshall(sOAPResponse));
            } else {
                if (test.getStubType() != StubType.remote) {
                    return null;
                }
                HttpClient httpClient = new HttpClient(this.iotRequest.getRequestId(), test.getStubUrl() + getStubLocation());
                httpClient.setTestContext(IOTUtils.F(this.iotRequest));
                String data = httpClient.get().getData();
                sDKLogger.info("Stub Response: " + data);
                rangeExtenderResponse = new RangeExtenderResponse(strMarshall, data, null, unmarshall(data));
            }
            return rangeExtenderResponse;
        } catch (Exception e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            return new RangeExtenderResponse(null, null, e11, null);
        }
    }
}
