package com.tplink.libtpinappmessaging.cloud.nbu.bean.iam;

/* JADX INFO: loaded from: classes6.dex */
public class Event {
    private String accountId;
    private String appType;
    private String materialId;

    /* JADX INFO: renamed from: os, reason: collision with root package name */
    private String f69640os;
    private String taskId;
    private String type;
    private long unixTimestampUtc;

    public String getAccountId() {
        return this.accountId;
    }

    public String getAppType() {
        return this.appType;
    }

    public String getMaterialId() {
        return this.materialId;
    }

    public String getOs() {
        return this.f69640os;
    }

    public String getTaskId() {
        return this.taskId;
    }

    public String getType() {
        return this.type;
    }

    public long getUnixTimestampUtc() {
        return this.unixTimestampUtc;
    }

    public void setAccountId(String str) {
        this.accountId = str;
    }

    public void setAppType(String str) {
        this.appType = str;
    }

    public void setMaterialId(String str) {
        this.materialId = str;
    }

    public void setOs(String str) {
        this.f69640os = str;
    }

    public void setTaskId(String str) {
        this.taskId = str;
    }

    public void setType(String str) {
        this.type = str;
    }

    public void setUnixTimestampUtc(long j11) {
        this.unixTimestampUtc = j11;
    }
}
