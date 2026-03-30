package com.tplinkra.iot.web;

/* JADX INFO: loaded from: classes7.dex */
public final class Cookie {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f72977a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f72978b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f72979c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f72980d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f72981e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f72982f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f72983g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f72984h;

    public String getComment() {
        return this.f72979c;
    }

    public String getDomain() {
        return this.f72980d;
    }

    public int getMaxAge() {
        return this.f72981e;
    }

    public String getName() {
        return this.f72977a;
    }

    public String getPath() {
        return this.f72982f;
    }

    public String getValue() {
        return this.f72978b;
    }

    public void setComment(String str) {
        this.f72979c = str;
    }

    public void setDomain(String str) {
        this.f72980d = str;
    }

    public void setHttpOnly(boolean z11) {
        this.f72984h = z11;
    }

    public void setMaxAge(int i11) {
        this.f72981e = i11;
    }

    public void setName(String str) {
        this.f72977a = str;
    }

    public void setPath(String str) {
        this.f72982f = str;
    }

    public void setSecure(boolean z11) {
        this.f72983g = z11;
    }

    public void setValue(String str) {
        this.f72978b = str;
    }
}
