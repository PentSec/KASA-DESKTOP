package com.tplinkra.iot.devices.camera.impl;

import com.tplinkra.iot.common.ListingResponse;

/* JADX INFO: loaded from: classes7.dex */
public class GetAllPersonDetectAreaResponse extends ListingResponse<PresetAttribute> {
    private Integer maximum;

    public Integer getMaximum() {
        return this.maximum;
    }

    public void setMaximum(Integer num) {
        this.maximum = num;
    }
}
