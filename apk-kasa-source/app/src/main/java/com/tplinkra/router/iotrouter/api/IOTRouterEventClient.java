package com.tplinkra.router.iotrouter.api;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.j;
import com.tplinkra.common.json.JsonUtils;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.device.DeviceClient;
import com.tplinkra.iot.messagebroker.impl.PostEventRequest;
import com.tplinkra.iot.messagebroker.impl.PostEventResponse;
import com.tplinkra.iot.util.IOTUtils;
import com.tplinkra.tplink.appserver.AppServer;
import com.tplinkra.tplink.appserver.impl.PassthroughRequest;
import com.tplinkra.tplink.appserver.impl.PassthroughResponse;

/* JADX INFO: loaded from: classes7.dex */
public class IOTRouterEventClient implements DeviceClient<IOTResponse> {
    private static final String PASSTHROUGH_REQUEST_METHOD = "iot.event";
    private static final SDKLogger logger = SDKLogger.v(IOTRouterEventClient.class);
    private AppServer appServer;
    private IOTRequest<PostEventRequest> request;

    public IOTRouterEventClient(AppServer appServer, IOTRequest<PostEventRequest> iOTRequest) {
        this.appServer = appServer;
        this.request = iOTRequest;
    }

    protected String getPassthroughRequest() {
        j jVar = new j();
        jVar.r(FirebaseAnalytics.Param.METHOD, PASSTHROUGH_REQUEST_METHOD);
        jVar.o("param", JsonUtils.q(this.request.getData()));
        return jVar.toString();
    }

    @Override // java.util.concurrent.Callable
    public IOTResponse call() throws Exception {
        return send();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.tplinkra.iot.device.DeviceClient
    public IOTResponse send() {
        try {
            PassthroughRequest passthroughRequest = new PassthroughRequest();
            passthroughRequest.setDeviceId(IOTUtils.u(this.request));
            passthroughRequest.setRequestData(getPassthroughRequest());
            IOTResponse<PassthroughResponse> iOTResponseC = this.appServer.c(this.request.cloneUsingBuilder().withAccountToken(IOTUtils.h(this.request)).withRequest(passthroughRequest).build());
            IOTResponseStatus status = iOTResponseC.getStatus();
            IOTResponseStatus iOTResponseStatus = IOTResponseStatus.SUCCESS;
            return status != iOTResponseStatus ? this.request.clone(iOTResponseC.getErrorCode().intValue(), iOTResponseC.getMsg()) : this.request.clone(iOTResponseStatus, new PostEventResponse());
        } catch (Exception e11) {
            logger.n(e11.getMessage(), e11);
            return this.request.clone(e11);
        }
    }
}
