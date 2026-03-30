package com.tplink.libtpcommonstream.stream.control.request;

import com.google.firebase.analytics.FirebaseAnalytics;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class Request {

    @c(FirebaseAnalytics.Param.METHOD)
    private String method;

    public Request(String method) {
        this.method = method;
    }

    public String getMethod() {
        return this.method;
    }

    public void setMethod(String method) {
        this.method = method;
    }
}
