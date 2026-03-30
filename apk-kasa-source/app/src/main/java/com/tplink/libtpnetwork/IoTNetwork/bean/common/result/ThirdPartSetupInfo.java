package com.tplink.libtpnetwork.IoTNetwork.bean.common.result;

import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class ThirdPartSetupInfo {

    @c("setup_code")
    private String setupCode;

    @c("setup_payload")
    private String setupPayload;

    public ThirdPartSetupInfo() {
    }

    public String getSetupCode() {
        return this.setupCode;
    }

    public String getSetupPayload() {
        return this.setupPayload;
    }

    public void setSetupCode(String str) {
        this.setupCode = str;
    }

    public void setSetupPayload(String str) {
        this.setupPayload = str;
    }

    public ThirdPartSetupInfo(String str, String str2) {
        this.setupCode = str;
        this.setupPayload = str2;
    }
}
