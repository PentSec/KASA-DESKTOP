package com.tplinkra.notifications.channels.push.ios;

import z3.c;

/* JADX INFO: loaded from: classes7.dex */
public class APS {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @c("content-available")
    private Integer f73478a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f73479b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @c("mutable-content")
    private Integer f73480c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f73481d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Alert f73482e;

    public Alert getAlert() {
        return this.f73482e;
    }

    public String getCategory() {
        return this.f73479b;
    }

    public Integer getContentAvailable() {
        return this.f73478a;
    }

    public Integer getMutableContent() {
        return this.f73480c;
    }

    public String getSound() {
        return this.f73481d;
    }

    public void setAlert(Alert alert) {
        this.f73482e = alert;
    }

    public void setCategory(String str) {
        this.f73479b = str;
    }

    public void setContentAvailable(Integer num) {
        this.f73478a = num;
    }

    public void setMutableContent(Integer num) {
        this.f73480c = num;
    }

    public void setSound(String str) {
        this.f73481d = str;
    }
}
