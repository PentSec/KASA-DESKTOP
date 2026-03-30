package com.tplink.libtpp2pstun.bean.request.cloudstunisready;

import com.google.firebase.analytics.FirebaseAnalytics;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class CheckStunWrapper {

    @c(FirebaseAnalytics.Param.METHOD)
    private String method;

    @c("params")
    private CheckStunContent params;

    public String getMethod() {
        return this.method;
    }

    public CheckStunContent getParams() {
        return this.params;
    }

    public void setMethod(String method) {
        this.method = method;
    }

    public void setParams(CheckStunContent params) {
        this.params = params;
    }
}
