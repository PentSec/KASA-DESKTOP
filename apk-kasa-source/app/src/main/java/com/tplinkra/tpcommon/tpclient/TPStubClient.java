package com.tplinkra.tpcommon.tpclient;

import ch0.c;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.config.Configuration;
import com.tplinkra.iot.config.StubType;
import com.tplinkra.iot.config.Test;
import com.tplinkra.iot.util.IOTUtils;
import com.tplinkra.network.transport.http.HttpClient;
import com.tplinkra.network.transport.http.HttpResponse;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public abstract class TPStubClient extends AbstractTPClient {
    private static final SDKLogger logger = SDKLogger.v(TPStubClient.class);

    public TPStubClient(IOTRequest iOTRequest, Object obj) {
        super(iOTRequest, obj);
    }

    protected abstract String getStubLocation(String str);

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.tplinkra.iot.device.DeviceClient
    public TPDeviceResponse send() {
        TPDeviceResponse tPDeviceResponse;
        try {
            String string = this.request.toString();
            logger.info("Stub Request: " + string);
            Test test = Configuration.getConfig().getTest();
            if (test.getStubType() == StubType.local) {
                try {
                    tPDeviceResponse = new TPDeviceResponse(null, null, c.r(new File(test.getStubLocation() + getStubLocation(string))));
                } catch (IOException e11) {
                    logger.n(e11.getMessage(), e11);
                    tPDeviceResponse = new TPDeviceResponse(null, e11, null);
                }
            } else {
                if (test.getStubType() != StubType.remote) {
                    return null;
                }
                HttpClient httpClient = new HttpClient(this.iotRequest.getRequestId(), test.getStubUrl() + getStubLocation(string));
                httpClient.setTestContext(IOTUtils.F(this.iotRequest));
                HttpResponse httpResponse = httpClient.get();
                tPDeviceResponse = new TPDeviceResponse(null, httpResponse.getException(), httpResponse.getData());
            }
        } catch (Exception e12) {
            tPDeviceResponse = new TPDeviceResponse(null, e12, null);
        }
        return tPDeviceResponse;
    }
}
