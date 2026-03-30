package com.tplinkra.iot.devices.camera.impl;

import com.tplinkra.iot.common.Response;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class GetPersonDetectAreaResponse extends Response {
    private List<DetectArea> detectAreaList;
    private Integer max;
    private Integer viewPointIndex;

    public List<DetectArea> getDetectAreaList() {
        return this.detectAreaList;
    }

    public Integer getMax() {
        return this.max;
    }

    public Integer getViewPointIndex() {
        return this.viewPointIndex;
    }

    public void setDetectAreaList(List<DetectArea> list) {
        this.detectAreaList = list;
    }

    public void setMax(Integer num) {
        this.max = num;
    }

    public void setViewPointIndex(Integer num) {
        this.viewPointIndex = num;
    }
}
