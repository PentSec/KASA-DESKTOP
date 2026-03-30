package com.tplink.iot.model.smart;

import com.tplink.iot.cloud.bean.smart.common.SmartInfo;

/* JADX INFO: compiled from: SmartActionEntityBean.java */
/* JADX INFO: loaded from: classes4.dex */
public class c extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SmartInfo f46659b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f46660c = 0;

    public c(SmartInfo smartInfo) {
        b(1);
        this.f46659b = smartInfo;
    }

    public SmartInfo c() {
        return this.f46659b;
    }

    public int d() {
        return this.f46660c;
    }

    public void e(int i11) {
        this.f46660c = i11;
    }
}
