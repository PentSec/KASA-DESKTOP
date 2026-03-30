package com.tplinkra.camera.impl;

import com.tplinkra.iot.common.Response;

/* JADX INFO: loaded from: classes4.dex */
public class PrepareSnapshotResponse extends Response {
    private String snapshotUrl;

    public String getSnapshotUrl() {
        return this.snapshotUrl;
    }

    public void setSnapshotUrl(String str) {
        this.snapshotUrl = str;
    }
}
