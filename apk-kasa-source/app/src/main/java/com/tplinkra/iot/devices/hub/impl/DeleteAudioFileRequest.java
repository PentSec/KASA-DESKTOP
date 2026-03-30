package com.tplinkra.iot.devices.hub.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.hub.AbstractHub;

/* JADX INFO: loaded from: classes7.dex */
public class DeleteAudioFileRequest extends Request {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f72857id;

    public String getId() {
        return this.f72857id;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractHub.deleteAudioFile;
    }

    public void setId(String str) {
        this.f72857id = str;
    }
}
