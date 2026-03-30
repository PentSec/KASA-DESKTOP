package com.tplinkra.iot.devices.camera.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.camera.AbstractCamera;

/* JADX INFO: loaded from: classes7.dex */
public class SetQuickResponseStateRequest extends Request {
    private Integer fileId;
    private Integer repeat;

    public Integer getFileId() {
        return this.fileId;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractCamera.setQuickResponseState;
    }

    public Integer getRepeat() {
        return this.repeat;
    }

    public void setFileId(Integer num) {
        this.fileId = num;
    }

    public void setRepeat(Integer num) {
        this.repeat = num;
    }
}
