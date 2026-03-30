package com.tplink.libtpmediastatistics.vo;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class ConnectionVO {
    private Integer natTypeApp;
    private Integer natTypeDev;
    private List<Integer> success = new ArrayList();
    private List<Integer> traverseTime = new ArrayList();
    private List<Integer> stopReason = new ArrayList();
    private List<List<Integer>> usageTimes = new ArrayList();
    private int watchTime = 0;
    private long flowUsed = 0;

    public void addData(OnceConnectionVO onceConnectionVO) {
        this.success.add(Integer.valueOf(onceConnectionVO.getSuccess()));
        this.traverseTime.add(Integer.valueOf(onceConnectionVO.getTraverseTime()));
        this.stopReason.add(Integer.valueOf(onceConnectionVO.getStopReason()));
        this.usageTimes.add(onceConnectionVO.getUsageTime());
        doAddFlowUsed(onceConnectionVO.getFlowUsed());
        doAddWatchTime(onceConnectionVO.getWatchTime());
    }

    public void doAddFlowUsed(long mFlow) {
        this.flowUsed += mFlow;
    }

    public void doAddWatchTime(int mTime) {
        this.watchTime += mTime;
    }

    public long getFlowUsed() {
        return this.flowUsed;
    }

    public Integer getNatTypeApp() {
        return this.natTypeApp;
    }

    public Integer getNatTypeDev() {
        return this.natTypeDev;
    }

    public List<Integer> getStopReason() {
        return this.stopReason;
    }

    public List<Integer> getSuccess() {
        return this.success;
    }

    public List<Integer> getTraverseTime() {
        return this.traverseTime;
    }

    public List<List<Integer>> getUsageTimes() {
        return this.usageTimes;
    }

    public int getWatchTime() {
        return this.watchTime;
    }

    public void setFlowUsed(long flowUsed) {
        this.flowUsed = flowUsed;
    }

    public void setNatTypeApp(Integer natTypeApp) {
        this.natTypeApp = natTypeApp;
    }

    public void setNatTypeDev(Integer natTypeDev) {
        this.natTypeDev = natTypeDev;
    }

    public void setStopReason(List<Integer> stopReason) {
        this.stopReason = stopReason;
    }

    public void setSuccess(List<Integer> success) {
        this.success = success;
    }

    public void setTraverseTime(List<Integer> traverseTime) {
        this.traverseTime = traverseTime;
    }

    public void setWatchTime(int watchTime) {
        this.watchTime = watchTime;
    }

    public String toString() {
        return "ConnectionVO{success=" + this.success + ", traverseTime=" + this.traverseTime + ", stopReason=" + this.stopReason + ", watchTime=" + this.watchTime + ", usageTimes=" + this.usageTimes + ", flowUsed=" + this.flowUsed + '}';
    }
}
