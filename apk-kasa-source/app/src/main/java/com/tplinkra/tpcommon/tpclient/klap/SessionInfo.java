package com.tplinkra.tpcommon.tpclient.klap;

/* JADX INFO: loaded from: classes7.dex */
public class SessionInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f73695a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f73696b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f73697c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f73698d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f73699e;

    public SessionInfo(String str, String str2, String str3, String str4, int i11) {
        this.f73695a = str;
        this.f73696b = str2;
        this.f73697c = str3;
        this.f73698d = str4;
        this.f73699e = i11;
    }

    public String getCookie() {
        return this.f73695a;
    }

    public String getIvb() {
        return this.f73698d;
    }

    public String getLdk() {
        return this.f73697c;
    }

    public String getLsk() {
        return this.f73696b;
    }

    public int getSeq() {
        return this.f73699e;
    }

    public void setCookie(String str) {
        this.f73695a = str;
    }

    public void setIvb(String str) {
        this.f73698d = str;
    }

    public void setLdk(String str) {
        this.f73697c = str;
    }

    public void setLsk(String str) {
        this.f73696b = str;
    }

    public void setSeq(int i11) {
        this.f73699e = i11;
    }
}
