package com.tplinkra.iotclient;

import com.tplinkra.common.utils.Utils;
import com.tplinkra.db.android.model.Device;
import com.tplinkra.network.common.URLBuilder;

/* JADX INFO: loaded from: classes7.dex */
public class InvocationUrlBuilder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f73005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f73006b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f73007c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f73008d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f73009e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f73010f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f73011g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f73012h;

    public InvocationUrlBuilder a(String str) {
        this.f73007c = str;
        return this;
    }

    public InvocationUrlBuilder b(String str) {
        this.f73010f = str;
        return this;
    }

    public String c() {
        URLBuilder uRLBuilder = new URLBuilder(this.f73005a);
        if (!Utils.h0(this.f73007c)) {
            uRLBuilder.a("token", this.f73007c);
        }
        if (!Utils.h0(this.f73008d)) {
            uRLBuilder.a("terminalId", this.f73008d);
        }
        if (!Utils.h0(this.f73006b)) {
            uRLBuilder.a("clientId", this.f73006b);
        }
        if (!Utils.h0(this.f73009e)) {
            uRLBuilder.a("requestId", this.f73009e);
        }
        if (!Utils.h0(this.f73010f)) {
            uRLBuilder.a(Device.APP_SERVER_URL, this.f73010f);
        }
        if (!Utils.h0(this.f73011g)) {
            uRLBuilder.a("skipAuthorization", this.f73011g);
        }
        if (!Utils.h0(this.f73012h)) {
            uRLBuilder.a("parentEventId", this.f73012h);
        }
        return uRLBuilder.b().toString();
    }

    public InvocationUrlBuilder d(String str) {
        this.f73006b = str;
        return this;
    }

    public InvocationUrlBuilder e(String str) {
        this.f73012h = str;
        return this;
    }

    public InvocationUrlBuilder f(String str) {
        this.f73009e = str;
        return this;
    }

    public InvocationUrlBuilder g(String str) {
        this.f73005a = str;
        return this;
    }

    public InvocationUrlBuilder h(String str) {
        this.f73011g = str;
        return this;
    }

    public InvocationUrlBuilder i(String str) {
        this.f73008d = str;
        return this;
    }
}
