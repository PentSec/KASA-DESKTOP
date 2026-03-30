package com.tplinkra.camera.impl;

import com.tplinkra.iot.common.Request;
import java.io.InputStream;

/* JADX INFO: loaded from: classes4.dex */
public class UpdatePreviewRequest extends Request {
    private Long accountId;
    private String deviceId;
    private String snapshotId;
    private Long snapshotSize;
    private InputStream snapshotStream;

    public Long getAccountId() {
        return this.accountId;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "updatePreview";
    }

    public String getSnapshotId() {
        return this.snapshotId;
    }

    public Long getSnapshotSize() {
        return this.snapshotSize;
    }

    public InputStream getSnapshotStream() {
        return this.snapshotStream;
    }

    public void setAccountId(Long l11) {
        this.accountId = l11;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setSnapshotId(String str) {
        this.snapshotId = str;
    }

    public void setSnapshotSize(Long l11) {
        this.snapshotSize = l11;
    }

    public void setSnapshotStream(InputStream inputStream) {
        this.snapshotStream = inputStream;
    }

    public UpdatePreviewRequest withAccountId(Long l11) {
        setAccountId(l11);
        return this;
    }

    public UpdatePreviewRequest withDeviceId(String str) {
        setDeviceId(str);
        return this;
    }

    public UpdatePreviewRequest withSnapshotId(String str) {
        setSnapshotId(str);
        return this;
    }

    public UpdatePreviewRequest withSnapshotSize(Long l11) {
        setSnapshotSize(l11);
        return this;
    }

    public UpdatePreviewRequest withSnapshotStream(InputStream inputStream) {
        setSnapshotStream(inputStream);
        return this;
    }
}
