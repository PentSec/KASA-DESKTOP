package com.tplinkra.router.iotrouter.api;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.j;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.util.IOTUtils;
import com.tplinkra.tplink.appserver.AppServer;
import com.tplinkra.tplink.appserver.AppServerFactory;
import com.tplinkra.tplink.appserver.impl.PassthroughRequest;
import com.tplinkra.tplink.appserver.impl.PassthroughResponse;

/* JADX INFO: loaded from: classes7.dex */
public class IOTRouterCloudClient extends AbstractIOTRouterClient {
    private static final String PASSTHROUGH_REQUEST_METHOD = "soap";
    private static final String SOAP_ACTION_FORMAT = "SOAPAction: %s";
    private static final SDKLogger logger = SDKLogger.v(IOTRouterCloudClient.class);
    private AppServer appServer;
    private String soapRequest;

    public IOTRouterCloudClient(IOTRequest iOTRequest, String str, Object obj, Class cls) {
        super(iOTRequest, str, obj, cls);
        this.appServer = AppServerFactory.getInstance();
        this.soapRequest = SoapHelper.marshall(obj);
    }

    public static String getPassthroughRequest(String str, String str2) {
        j jVar = new j();
        jVar.r(FirebaseAnalytics.Param.METHOD, PASSTHROUGH_REQUEST_METHOD);
        j jVar2 = new j();
        jVar.o("param", jVar2);
        jVar2.r("action", String.format(SOAP_ACTION_FORMAT, str));
        jVar2.r("envelope", str2);
        return jVar.toString();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.tplinkra.iot.device.DeviceClient
    public IOTRouterResponse send() {
        IOTRouterResponse iOTRouterResponse;
        try {
            PassthroughRequest passthroughRequest = new PassthroughRequest();
            passthroughRequest.setDeviceId(IOTRouterUtils.getRouterContext(this.iotRequest.getIotContext()).getDeviceId());
            passthroughRequest.setRequestData(getPassthroughRequest(this.soapAction, this.soapRequest));
            String appServerUrl = IOTUtils.t(this.iotRequest).getAppServerUrl();
            if (!TextUtils.a(appServerUrl)) {
                passthroughRequest.setAppServerUrl(appServerUrl);
            }
            try {
                IOTResponse<PassthroughResponse> iOTResponseC = this.appServer.c(IOTRequest.builder().withAccountToken(IOTUtils.h(this.iotRequest)).withRequest(passthroughRequest).withRequestId(this.iotRequest.getRequestId()).build());
                if (iOTResponseC.getStatus() != IOTResponseStatus.SUCCESS) {
                    iOTRouterResponse = new IOTRouterResponse(this.soapRequest, null, iOTResponseC, null, null);
                } else {
                    String strW = Utils.W(Utils.s0(iOTResponseC.getData().getResponseData()), "data");
                    iOTRouterResponse = new IOTRouterResponse(this.soapRequest, strW, iOTResponseC, null, SoapHelper.unmarshall(strW, this.responseClz));
                }
                return iOTRouterResponse;
            } catch (Exception e11) {
                return new IOTRouterResponse(this.soapRequest, null, null, e11, null);
            }
        } catch (Exception e12) {
            return new IOTRouterResponse(null, null, null, e12, null);
        }
    }
}
