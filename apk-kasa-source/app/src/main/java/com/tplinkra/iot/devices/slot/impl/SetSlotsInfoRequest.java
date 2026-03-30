package com.tplinkra.iot.devices.slot.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.slot.Slots;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class SetSlotsInfoRequest extends Request {
    private List<SlotInfo> slotInfoList;

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return Slots.setSlotsInfo;
    }

    public List<SlotInfo> getSlotInfoList() {
        return this.slotInfoList;
    }

    public void setSlotInfoList(List<SlotInfo> list) {
        this.slotInfoList = list;
    }
}
