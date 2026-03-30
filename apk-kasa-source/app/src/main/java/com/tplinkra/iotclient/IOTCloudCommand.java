package com.tplinkra.iotclient;

import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;

/* JADX INFO: loaded from: classes7.dex */
public class IOTCloudCommand implements Runnable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final SDKLogger f73002c = SDKLogger.v(IOTCloudCommand.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AbstractIOTCloudClient f73003a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private IOTRequest f73004b;

    public IOTCloudCommand(AbstractIOTCloudClient abstractIOTCloudClient, IOTRequest iOTRequest) {
        this.f73003a = abstractIOTCloudClient;
        this.f73004b = iOTRequest;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            IOTResponse iOTResponseInvoke = this.f73003a.invoke(this.f73004b);
            if (this.f73004b.getResponseHandler() != null) {
                this.f73004b.getResponseHandler().handle(iOTResponseInvoke);
            }
        } catch (Exception e11) {
            f73002c.n(e11.getMessage(), e11);
        }
    }
}
