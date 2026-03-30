package com.tplinkra.iot.devices.camera.impl;

import com.tplinkra.iot.common.Response;
import com.tplinkra.iot.devices.common.UpnpEntry;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class GetUpnpStatusResponse extends Response {
    private List<UpnpEntry> entryList;

    public List<UpnpEntry> getEntryList() {
        return this.entryList;
    }

    public void setEntryList(List<UpnpEntry> list) {
        this.entryList = list;
    }
}
