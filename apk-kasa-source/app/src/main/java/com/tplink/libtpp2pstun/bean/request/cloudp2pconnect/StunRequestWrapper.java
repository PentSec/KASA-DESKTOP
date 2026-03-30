package com.tplink.libtpp2pstun.bean.request.cloudp2pconnect;

import com.google.firebase.analytics.FirebaseAnalytics;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class StunRequestWrapper {

    @c(FirebaseAnalytics.Param.METHOD)
    private String method;

    @c("params")
    private StunRequestContent params;

    public String getMethod() {
        return this.method;
    }

    public StunRequestContent getParams() {
        return this.params;
    }

    public void setMethod(String method) {
        this.method = method;
    }

    public void setParams(StunRequestContent params) {
        this.params = params;
    }
}
