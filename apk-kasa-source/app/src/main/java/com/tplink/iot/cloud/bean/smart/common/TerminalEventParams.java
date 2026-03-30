package com.tplink.iot.cloud.bean.smart.common;

/* JADX INFO: loaded from: classes4.dex */
public class TerminalEventParams {
    private String placeId;

    @EventType
    private String terminalActionTypeEnum;
    private String terminalId;

    public TerminalEventParams(String str, String str2, String str3) {
        this.terminalId = str;
        this.placeId = str2;
        this.terminalActionTypeEnum = str3;
    }

    public String getPlaceId() {
        return this.placeId;
    }

    public String getTerminalActionTypeEnum() {
        return this.terminalActionTypeEnum;
    }

    public String getTerminalId() {
        return this.terminalId;
    }

    public void setPlaceId(String str) {
        this.placeId = str;
    }

    public void setTerminalActionTypeEnum(String str) {
        this.terminalActionTypeEnum = str;
    }

    public void setTerminalId(String str) {
        this.terminalId = str;
    }
}
