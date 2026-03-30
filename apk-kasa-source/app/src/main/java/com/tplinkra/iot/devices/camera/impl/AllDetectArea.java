package com.tplinkra.iot.devices.camera.impl;

import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class AllDetectArea {
    public List<DetectArea> area;
    public Integer max;
    public Integer viewpoint;

    public List<DetectArea> getArea() {
        return this.area;
    }

    public Integer getMax() {
        return this.max;
    }

    public Integer getViewpoint() {
        return this.viewpoint;
    }

    public void setArea(List<DetectArea> list) {
        this.area = list;
    }

    public void setMax(Integer num) {
        this.max = num;
    }

    public void setViewpoint(Integer num) {
        this.viewpoint = num;
    }
}
