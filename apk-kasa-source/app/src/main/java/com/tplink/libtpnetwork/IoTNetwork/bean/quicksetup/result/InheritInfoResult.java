package com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result;

import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class InheritInfoResult {

    @c("inherit_status")
    private boolean inheritStatus;

    public InheritInfoResult() {
    }

    public boolean isInheritStatus() {
        return this.inheritStatus;
    }

    public void setInheritStatus(boolean z11) {
        this.inheritStatus = z11;
    }

    public InheritInfoResult(boolean z11) {
        this.inheritStatus = z11;
    }
}
