package com.tplinkra.activitycenter.impl;

import com.tplinkra.iot.common.Request;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class BatchDeleteActivityRequest extends Request {
    private CameraActivityOptions cameraActivityOptions;
    private List<String> ids;

    public CameraActivityOptions getCameraActivityOptions() {
        return this.cameraActivityOptions;
    }

    public List<String> getIds() {
        return this.ids;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "deleteActivities";
    }

    public void setCameraActivityOptions(CameraActivityOptions cameraActivityOptions) {
        this.cameraActivityOptions = cameraActivityOptions;
    }

    public void setIds(List<String> list) {
        this.ids = list;
    }
}
