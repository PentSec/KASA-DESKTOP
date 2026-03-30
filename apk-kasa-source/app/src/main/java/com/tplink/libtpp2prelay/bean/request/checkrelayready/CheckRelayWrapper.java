package com.tplink.libtpp2prelay.bean.request.checkrelayready;

import com.google.firebase.analytics.FirebaseAnalytics;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class CheckRelayWrapper {

    @c(FirebaseAnalytics.Param.METHOD)
    private String method;

    @c("params")
    private CheckRelayContent params;

    public String getMethod() {
        return this.method;
    }

    public CheckRelayContent getParams() {
        return this.params;
    }

    public void setMethod(String method) {
        this.method = method;
    }

    public void setParams(CheckRelayContent params) {
        this.params = params;
    }
}
