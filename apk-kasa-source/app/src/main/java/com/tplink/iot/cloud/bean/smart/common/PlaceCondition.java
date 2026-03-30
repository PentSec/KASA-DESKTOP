package com.tplink.iot.cloud.bean.smart.common;

import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class PlaceCondition {

    @EventType
    private String eventType;
    private String placeId;
    private PlaceInfo placeInfo;
    private String settingType = "EVERY_DEVICE";
    private List<String> terminalIds;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        PlaceCondition placeCondition = (PlaceCondition) obj;
        return Objects.equals(this.placeId, placeCondition.placeId) && Objects.equals(this.eventType, placeCondition.eventType) && Objects.equals(this.settingType, placeCondition.settingType) && Objects.equals(this.terminalIds, placeCondition.terminalIds) && Objects.equals(this.placeInfo, placeCondition.placeInfo);
    }

    public String getEventType() {
        return this.eventType;
    }

    public String getPlaceId() {
        return this.placeId;
    }

    public PlaceInfo getPlaceInfo() {
        return this.placeInfo;
    }

    public String getSettingType() {
        return this.settingType;
    }

    public List<String> getTerminalIds() {
        return this.terminalIds;
    }

    public int hashCode() {
        return Objects.hash(this.placeId, this.eventType, this.settingType, this.terminalIds, this.placeInfo);
    }

    public void setEventType(String str) {
        this.eventType = str;
    }

    public void setPlaceId(String str) {
        this.placeId = str;
    }

    public void setPlaceInfo(PlaceInfo placeInfo) {
        this.placeInfo = placeInfo;
    }

    public void setSettingType(String str) {
        this.settingType = str;
    }

    public void setTerminalIds(List<String> list) {
        this.terminalIds = list;
    }
}
