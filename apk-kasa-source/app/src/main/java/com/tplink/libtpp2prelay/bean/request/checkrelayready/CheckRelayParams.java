package com.tplink.libtpp2prelay.bean.request.checkrelayready;

import com.google.firebase.analytics.FirebaseAnalytics;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class CheckRelayParams {

    @c(FirebaseAnalytics.Param.METHOD)
    private String method;

    @c("relay")
    private CheckRelayBeanWrapper relay;

    public String getMethod() {
        return this.method;
    }

    public CheckRelayBeanWrapper getRelay() {
        return this.relay;
    }

    public void setMethod(String method) {
        this.method = method;
    }

    public void setRelay(CheckRelayBeanWrapper relay) {
        this.relay = relay;
    }
}
