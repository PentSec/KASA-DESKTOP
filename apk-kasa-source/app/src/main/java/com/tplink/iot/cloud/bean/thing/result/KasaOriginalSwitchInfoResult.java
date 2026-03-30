package com.tplink.iot.cloud.bean.thing.result;

/* JADX INFO: loaded from: classes4.dex */
public class KasaOriginalSwitchInfoResult {
    private int position;
    private int slotNumber;
    private String subThingName;

    public KasaOriginalSwitchInfoResult() {
    }

    public int getPosition() {
        return this.position;
    }

    public int getSlotNumber() {
        return this.slotNumber;
    }

    public String getSubThingName() {
        return this.subThingName;
    }

    public void setPosition(int i11) {
        this.position = i11;
    }

    public void setSlotNumber(int i11) {
        this.slotNumber = i11;
    }

    public void setSubThingName(String str) {
        this.subThingName = str;
    }

    public KasaOriginalSwitchInfoResult(int i11, int i12, String str) {
        this.slotNumber = i11;
        this.position = i12;
        this.subThingName = str;
    }
}
