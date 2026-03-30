package com.tplink.iot.dailysummary.network.bean.result;

import androidx.annotation.Nullable;
import com.tplink.iot.dailysummary.network.bean.common.Summary;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class SummaryResult {
    private String date;
    private List<Summary> summaryList;

    @Nullable
    public String getDate() {
        return this.date;
    }

    @Nullable
    public List<Summary> getSummaryList() {
        return this.summaryList;
    }

    public void setDate(String str) {
        this.date = str;
    }

    public void setSummaryList(List<Summary> list) {
        this.summaryList = list;
    }

    public String toString() {
        return "SummaryResult{date='" + this.date + "', summaryList=" + this.summaryList + '}';
    }
}
