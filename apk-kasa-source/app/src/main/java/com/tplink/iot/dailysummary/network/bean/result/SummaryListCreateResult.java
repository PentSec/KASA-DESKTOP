package com.tplink.iot.dailysummary.network.bean.result;

import com.tplink.iot.dailysummary.network.bean.common.Summary;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class SummaryListCreateResult {
    private List<Summary> summaryList;

    public List<Summary> getSummaryList() {
        return this.summaryList;
    }

    public void setSummaryList(List<Summary> list) {
        this.summaryList = list;
    }
}
