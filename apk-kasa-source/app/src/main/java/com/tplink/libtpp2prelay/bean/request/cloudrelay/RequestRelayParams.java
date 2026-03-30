package com.tplink.libtpp2prelay.bean.request.cloudrelay;

import com.google.firebase.analytics.FirebaseAnalytics;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class RequestRelayParams {

    @c(FirebaseAnalytics.Param.METHOD)
    private String method;

    @c("relay")
    private RequestRelayBeanWrapper relay;

    public String getMethod() {
        return this.method;
    }

    public RequestRelayBeanWrapper getRelay() {
        return this.relay;
    }

    public void setMethod(String method) {
        this.method = method;
    }

    public void setRelay(RequestRelayBeanWrapper relay) {
        this.relay = relay;
    }
}
