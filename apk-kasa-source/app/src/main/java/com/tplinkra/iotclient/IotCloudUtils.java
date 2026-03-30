package com.tplinkra.iotclient;

import androidx.core.app.NotificationCompat;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.j;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.db.android.model.lightingeffects.LocalDBAbstractLightingEffect;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.authentication.AuthenticationConstants;
import com.tplinkra.iot.config.Configuration;
import com.tplinkra.iot.config.IOT;
import com.tplinkra.iot.config.IOTCloud;
import com.tplinkra.iot.factory.RequestFactory;
import com.tplinkra.iot.util.IOTUtils;
import com.tplinkra.network.protocol.SDKTrustManager;
import com.tplinkra.network.transport.http.HttpClient;
import com.tplinkra.network.transport.http.HttpResponse;
import io.netty.handler.codec.http.HttpHeaders;

/* JADX INFO: loaded from: classes7.dex */
public class IotCloudUtils {
    public static IOTResponse a(IOTRequest iOTRequest, String str, String str2) {
        HttpClient httpClient = new HttpClient(str, str2);
        httpClient.setTestContext(IOTUtils.F(iOTRequest));
        if (iOTRequest.getTimeout() != null) {
            httpClient.setReadTimeout(iOTRequest.getTimeout().intValue());
        }
        if (d()) {
            httpClient.setSslContext(new SDKTrustManager(false).getSSLContext());
        }
        return c(iOTRequest, httpClient.get());
    }

    public static IOTResponse b(String str, IOTRequest iOTRequest) {
        HttpClient httpClient = new HttpClient(iOTRequest.getRequestId(), str);
        httpClient.setRequest(Utils.A0(iOTRequest));
        httpClient.b("Content-Type", HttpHeaders.Values.APPLICATION_JSON);
        httpClient.setTestContext(IOTUtils.F(iOTRequest));
        if (d()) {
            httpClient.setSslContext(new SDKTrustManager(false).getSSLContext());
        }
        return c(iOTRequest, httpClient.i());
    }

    public static IOTResponse c(IOTRequest iOTRequest, HttpResponse httpResponse) {
        if (httpResponse.getException() != null) {
            return iOTRequest.clone(httpResponse.getException());
        }
        j jVarS0 = Utils.s0(httpResponse.getData());
        IOTResponse iOTResponse = new IOTResponse();
        if (jVarS0.v("status")) {
            iOTResponse.setStatus(IOTResponseStatus.valueOf(jVarS0.s("status").j()));
        }
        if (jVarS0.v("requestId")) {
            iOTResponse.setRequestId(jVarS0.s("requestId").j());
        }
        if (jVarS0.v("correlationId")) {
            iOTResponse.setCorrelationId(jVarS0.s("correlationId").j());
        }
        if (jVarS0.v("code")) {
            iOTResponse.setErrorCode(Integer.valueOf(jVarS0.s("code").c()));
        }
        if (jVarS0.v(NotificationCompat.CATEGORY_MESSAGE)) {
            iOTResponse.setMsg(jVarS0.s(NotificationCompat.CATEGORY_MESSAGE).j());
        }
        if (jVarS0.v(AuthenticationConstants.FACET_REGION)) {
            iOTResponse.setRegion(jVarS0.s(AuthenticationConstants.FACET_REGION).j());
        }
        if (jVarS0.v(LocalDBAbstractLightingEffect.VERSION)) {
            iOTResponse.setVersion(Integer.valueOf(jVarS0.s(LocalDBAbstractLightingEffect.VERSION).c()));
        }
        if (jVarS0.v("data")) {
            iOTResponse.setData(Utils.B(jVarS0.u("data"), RequestFactory.c(Utils.W(jVarS0, "module"), Utils.W(jVarS0, FirebaseAnalytics.Param.METHOD))));
        }
        return iOTResponse;
    }

    private static boolean d() {
        IOTCloud iotCloud;
        IOT iot = Configuration.getConfig().getIot();
        if (iot == null || (iotCloud = iot.getIotCloud()) == null) {
            return false;
        }
        return Utils.O(iotCloud.getVerifyCertificate(), false);
    }
}
