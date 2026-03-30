package com.tplink.hellotp.model;

import com.tplink.libtpmediastatistics.SSLClient;

/* JADX INFO: loaded from: classes3.dex */
public class CloudInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f21607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f21608b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f21609c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f21610d;

    public String getServer() {
        return SSLClient.HTTPS_PREFIX + this.f21608b;
    }

    public String getUsername() {
        return this.f21607a;
    }

    public void setBinded(boolean z11) {
        this.f21609c = z11;
    }

    public void setIsSPConnectedToCloud(boolean z11) {
        this.f21610d = z11;
    }

    public void setServer(String str) {
        this.f21608b = str;
    }

    public void setUsername(String str) {
        this.f21607a = str;
    }
}
