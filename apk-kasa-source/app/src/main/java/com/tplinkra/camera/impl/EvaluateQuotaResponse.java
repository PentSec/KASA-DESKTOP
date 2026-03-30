package com.tplinkra.camera.impl;

import com.tplinkra.camera.model.Quota;
import com.tplinkra.iot.common.Response;

/* JADX INFO: loaded from: classes4.dex */
public class EvaluateQuotaResponse extends Response {
    private Quota quota;

    public Quota getQuota() {
        return this.quota;
    }

    public void setQuota(Quota quota) {
        this.quota = quota;
    }
}
