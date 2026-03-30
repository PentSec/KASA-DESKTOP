package com.tplinkra.notifications.channels.push.ios;

import java.util.List;
import z3.c;

/* JADX INFO: loaded from: classes7.dex */
public class Alert {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f73483a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f73484b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @c("title-loc-key")
    private String f73485c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @c("title-loc-args")
    private List<String> f73486d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @c("loc-key")
    private String f73487e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @c("loc-args")
    private List<String> f73488f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @c("action-loc-key")
    private String f73489g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f73490h;

    public String getActionLocKey() {
        return this.f73489g;
    }

    public String getBody() {
        return this.f73484b;
    }

    public String getLaunchImage() {
        return this.f73490h;
    }

    public List<String> getLocArgs() {
        return this.f73488f;
    }

    public String getLocKey() {
        return this.f73487e;
    }

    public String getTitle() {
        return this.f73483a;
    }

    public List<String> getTitleLocArgs() {
        return this.f73486d;
    }

    public String getTitleLocKey() {
        return this.f73485c;
    }

    public void setActionLocKey(String str) {
        this.f73489g = str;
    }

    public void setBody(String str) {
        this.f73484b = str;
    }

    public void setLaunchImage(String str) {
        this.f73490h = str;
    }

    public void setLocArgs(List<String> list) {
        this.f73488f = list;
    }

    public void setLocKey(String str) {
        this.f73487e = str;
    }

    public void setTitle(String str) {
        this.f73483a = str;
    }

    public void setTitleLocArgs(List<String> list) {
        this.f73486d = list;
    }

    public void setTitleLocKey(String str) {
        this.f73485c = str;
    }
}
