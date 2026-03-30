package com.tplink.libtpp2prelay.bean.request.cloudrelay;

import com.google.firebase.analytics.FirebaseAnalytics;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class RequestRelayWrapper {

    @c(FirebaseAnalytics.Param.METHOD)
    private String method;

    @c("params")
    private RequestRelayContent params;

    public String getMethod() {
        return this.method;
    }

    public RequestRelayContent getParams() {
        return this.params;
    }

    public void setMethod(String method) {
        this.method = method;
    }

    public void setParams(RequestRelayContent params) {
        this.params = params;
    }
}
