package com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result;

import java.io.Serializable;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class QuickSetupComponentBean implements Serializable {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f70265id;

    @c("ver_code")
    private int verCode;

    public String getId() {
        return this.f70265id;
    }

    public int getVerCode() {
        return this.verCode;
    }

    public void setId(String str) {
        this.f70265id = str;
    }

    public void setVerCode(int i11) {
        this.verCode = i11;
    }
}
