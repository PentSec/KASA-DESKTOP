package com.tplink.iot.cloud.bean.regioncode.result;

/* JADX INFO: loaded from: classes4.dex */
public class RegionCodeStatusResult {
    private Boolean conflict;
    private Boolean modify;
    private String regionCode;

    public Boolean getConflict() {
        return this.conflict;
    }

    public Boolean getModify() {
        return this.modify;
    }

    public String getRegionCode() {
        return this.regionCode;
    }

    public void setConflict(Boolean bool) {
        this.conflict = bool;
    }

    public void setModify(Boolean bool) {
        this.modify = bool;
    }

    public void setRegionCode(String str) {
        this.regionCode = str;
    }
}
