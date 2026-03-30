package com.tplinkra.activitycenter.impl;

import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes4.dex */
public class DeleteActivityRequest extends Request {
    private CameraActivityOptions cameraActivityOptions;
    private String eventId;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f72110id;

    public CameraActivityOptions getCameraActivityOptions() {
        return this.cameraActivityOptions;
    }

    public String getEventId() {
        return this.eventId;
    }

    public String getId() {
        return this.f72110id;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "deleteActivity";
    }

    public void setCameraActivityOptions(CameraActivityOptions cameraActivityOptions) {
        this.cameraActivityOptions = cameraActivityOptions;
    }

    public void setEventId(String str) {
        this.eventId = str;
    }

    public void setId(String str) {
        this.f72110id = str;
    }
}
