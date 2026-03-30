package com.tplinkra.router.iotrouter.api;

import ch0.c;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.config.Configuration;
import com.tplinkra.iot.config.StubType;
import com.tplinkra.iot.config.Test;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.util.IOTUtils;
import com.tplinkra.network.transport.http.HttpClient;
import java.io.File;
import java.io.IOException;
import org.eclipse.paho.client.mqttv3.MqttTopic;

/* JADX INFO: loaded from: classes7.dex */
public class IOTRouterStubClient extends AbstractIOTRouterClient {
    private static final SDKLogger logger = SDKLogger.v(IOTRouterStubClient.class);

    public IOTRouterStubClient(IOTRequest iOTRequest, String str, Object obj, Class cls) {
        super(iOTRequest, str, obj, cls);
    }

    private String getSOAPResponse() throws IOException {
        File file = new File(Configuration.getConfig().getTest().getStubLocation() + getStubLocation());
        if (file.exists()) {
            return c.r(file);
        }
        logger.m(file.getAbsolutePath() + " does not exist.");
        return null;
    }

    private String getStubLocation() throws IOException {
        String string;
        DeviceContextImpl deviceContextImpl = (DeviceContextImpl) IOTUtils.t(this.iotRequest);
        if (Utils.h0(deviceContextImpl.getStub())) {
            StringBuilder sb2 = new StringBuilder();
            String str = this.soapAction;
            sb2.append(str.substring(str.lastIndexOf(MqttTopic.TOPIC_LEVEL_SEPARATOR)));
            sb2.append(".xml");
            string = sb2.toString();
        } else {
            string = deviceContextImpl.getStub() + ".xml";
        }
        return "/stubs/router/sr20" + string;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.tplinkra.iot.device.DeviceClient
    public IOTRouterResponse send() {
        IOTRouterResponse iOTRouterResponse;
        try {
            String strMarshall = SoapHelper.marshall(this.request);
            SDKLogger sDKLogger = logger;
            sDKLogger.info("Request: " + strMarshall);
            Test test = Configuration.getConfig().getTest();
            if (test.getStubType() == StubType.local) {
                String sOAPResponse = getSOAPResponse();
                sDKLogger.info("Stub Response: " + sOAPResponse);
                iOTRouterResponse = new IOTRouterResponse(strMarshall, sOAPResponse, null, null, sOAPResponse != null ? SoapHelper.unmarshall(sOAPResponse, this.responseClz) : null);
            } else {
                if (test.getStubType() != StubType.remote) {
                    return null;
                }
                HttpClient httpClient = new HttpClient(this.iotRequest.getRequestId(), test.getStubUrl() + getStubLocation());
                httpClient.setTestContext(IOTUtils.F(this.iotRequest));
                String data = httpClient.get().getData();
                sDKLogger.info("Stub Response: " + data);
                iOTRouterResponse = new IOTRouterResponse(strMarshall, data, null, null, SoapHelper.unmarshall(data, this.responseClz));
            }
        } catch (Exception e11) {
            iOTRouterResponse = new IOTRouterResponse(null, null, null, e11, null);
        }
        return iOTRouterResponse;
    }
}
