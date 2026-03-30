package com.tplink.libtpmediastatistics.vo;

import com.tplink.libtpmediastatistics.StopReason;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class OnceConnectionVO {
    private int success;
    private int traverseTime;
    private int stopReason = StopReason.USER_CLOSE.value();
    private int watchTime = 0;
    private long flowUsed = 0;
    private List<Integer> usageTime = new ArrayList();

    public void addUsageTime(int usageTime) {
        this.usageTime.add(Integer.valueOf(usageTime));
    }

    public long getFlowUsed() {
        return this.flowUsed;
    }

    public int getStopReason() {
        return this.stopReason;
    }

    public int getSuccess() {
        return this.success;
    }

    public int getTraverseTime() {
        return this.traverseTime;
    }

    public List<Integer> getUsageTime() {
        return this.usageTime;
    }

    public int getWatchTime() {
        return this.watchTime;
    }

    public void setFlowUsed(long flowUsed) {
        this.flowUsed = flowUsed;
    }

    public void setStopReason(int stopReason) {
        this.stopReason = stopReason;
    }

    public void setSuccess(int success) {
        this.success = success;
    }

    public void setTraverseTime(int traverseTime) {
        this.traverseTime = traverseTime;
    }

    public void setWatchTime(int watchTime) {
        this.watchTime = watchTime;
    }
}
