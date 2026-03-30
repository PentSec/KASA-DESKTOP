package com.tplink.iot.dailysummary.network.bean.params;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class SummaryCreateProgressParams {
    private List<SummaryCreateEventParams> dateEventIdList;
    private String deviceId;

    public List<SummaryCreateEventParams> getDateEventIdList() {
        return this.dateEventIdList;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public void setDateEventIdList(List<SummaryCreateEventParams> list) {
        this.dateEventIdList = list;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[");
        if (this.dateEventIdList == null) {
            sb2.append("null");
        } else {
            for (int i11 = 0; i11 < this.dateEventIdList.size(); i11++) {
                sb2.append(this.dateEventIdList.get(i11).toString());
                if (i11 < this.dateEventIdList.size() - 1) {
                    sb2.append(", ");
                }
            }
        }
        sb2.append("]");
        return "SummaryCreateProgressParams{deviceId = '" + this.deviceId + "', dateEventIdList = " + sb2.toString() + '}';
    }
}
