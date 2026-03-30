package com.tplinkra.iot.devices.common;

import com.tplinkra.iot.common.Response;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class GetFirmwareListResponse extends Response {
    private List<Firmware> fwList;

    public List<Firmware> getFwList() {
        return this.fwList;
    }

    public void setFwList(List<Firmware> list) {
        this.fwList = list;
    }
}
