package com.tplink.iot.dailysummary.network.bean.params;

import com.tplink.iot.dailysummary.network.bean.common.DeleteSummaryInfo;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class DeleteSummaryParams {
    private List<DeleteSummaryInfo> dateList;
    private String deviceId;

    public List<DeleteSummaryInfo> getDateList() {
        return this.dateList;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public void setDateList(List<DeleteSummaryInfo> list) {
        this.dateList = list;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }
}
