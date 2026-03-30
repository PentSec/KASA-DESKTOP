package com.tplink.iot.dailysummary.network.bean.result;

import com.tplink.iot.dailysummary.network.bean.common.SummaryClip;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class SummaryClipInfoResult {
    private List<SummaryClip> clipList;
    private long clipSize;
    private String date;
    private long duration;
    private int status;
    private String uuid;

    public List<SummaryClip> getClipList() {
        return this.clipList;
    }

    public long getClipSize() {
        return this.clipSize;
    }

    public String getDate() {
        return this.date;
    }

    public long getDuration() {
        return this.duration;
    }

    public int getStatus() {
        return this.status;
    }

    public String getUuid() {
        return this.uuid;
    }

    public void setClipList(List<SummaryClip> list) {
        this.clipList = list;
    }

    public void setClipSize(long j11) {
        this.clipSize = j11;
    }

    public void setDate(String str) {
        this.date = str;
    }

    public void setDuration(long j11) {
        this.duration = j11;
    }

    public void setStatus(int i11) {
        this.status = i11;
    }

    public void setUuid(String str) {
        this.uuid = str;
    }

    public String toString() {
        return "SummaryClipInfoResult{uuid='" + this.uuid + "', date='" + this.date + "', duration=" + this.duration + ", clipSize=" + this.clipSize + ", status=" + this.status + ", clipList=" + this.clipList + '}';
    }
}
