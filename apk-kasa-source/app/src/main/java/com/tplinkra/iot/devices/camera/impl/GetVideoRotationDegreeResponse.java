package com.tplinkra.iot.devices.camera.impl;

import com.tplinkra.iot.common.Response;

/* JADX INFO: loaded from: classes7.dex */
public class GetVideoRotationDegreeResponse extends Response {
    private Integer rotationDegree;

    public Integer getRotationDegree() {
        return this.rotationDegree;
    }

    public void setRotationDegree(Integer num) {
        this.rotationDegree = num;
    }
}
