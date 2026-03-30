package com.tplink.libtpstreampreconnect.bean;

/* JADX INFO: loaded from: classes6.dex */
public class NatStatistics {
    public static final int STATUS_FAILURE_UNKNOWN = -1;
    private int failureReason;
    private long penetrationTime;

    public int getFailureReason() {
        return this.failureReason;
    }

    public long getPenetrationTime() {
        return this.penetrationTime;
    }

    public void setFailureReason(int failureReason) {
        this.failureReason = failureReason;
    }

    public void setPenetrationTime(long penetrationTime) {
        this.penetrationTime = penetrationTime;
    }

    public String toString() {
        return "failureReason : ".concat(String.valueOf(this.failureReason)).concat("   penetrationTime : ").concat(String.valueOf(this.penetrationTime));
    }
}
