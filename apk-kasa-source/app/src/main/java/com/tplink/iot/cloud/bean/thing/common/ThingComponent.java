package com.tplink.iot.cloud.bean.thing.common;

import z3.c;

/* JADX INFO: loaded from: classes4.dex */
public class ThingComponent {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f24859id;

    @c("ver_code")
    private int verCode;

    public String getId() {
        return this.f24859id;
    }

    public int getVerCode() {
        return this.verCode;
    }

    public void setId(String str) {
        this.f24859id = str;
    }

    public void setVerCode(int i11) {
        this.verCode = i11;
    }
}
