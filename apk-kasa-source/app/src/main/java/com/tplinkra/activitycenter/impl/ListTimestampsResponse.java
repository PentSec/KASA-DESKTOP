package com.tplinkra.activitycenter.impl;

import com.tplinkra.iot.common.Response;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ListTimestampsResponse extends Response {
    private List<Long> dateList;

    public List<Long> getDateList() {
        return this.dateList;
    }

    public void setDateList(List<Long> list) {
        this.dateList = list;
    }
}
