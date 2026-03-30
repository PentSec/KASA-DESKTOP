package com.tplink.iot.cloud.bean.cloudvideo.result;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes4.dex */
public class TrialResult {
    private long endTime;
    private long remainTime;
    private String status;

    @Retention(RetentionPolicy.SOURCE)
    public @interface TrialStatus {
        public static final String ACTIVE = "active";
        public static final String EXPIRED = "expired";
        public static final String PAUSED = "paused";
    }

    public long getEndTime() {
        return this.endTime;
    }

    public long getRemainTime() {
        return this.remainTime;
    }

    public String getStatus() {
        return this.status;
    }

    public void setEndTime(long j11) {
        this.endTime = j11;
    }

    public void setRemainTime(long j11) {
        this.remainTime = j11;
    }

    public void setStatus(String str) {
        this.status = str;
    }
}
