package com.tplink.cloud.bean.update.result;

/* JADX INFO: loaded from: classes3.dex */
public class AppVersionResult implements Cloneable {
    private int appUpdateType;
    private String appUrl;
    private String size;
    private int versionCode;
    private String versionLog;
    private String versionName;

    public int getAppUpdateType() {
        return this.appUpdateType;
    }

    public String getAppUrl() {
        return this.appUrl;
    }

    public String getSize() {
        return this.size;
    }

    public int getVersionCode() {
        return this.versionCode;
    }

    public String getVersionLog() {
        return this.versionLog;
    }

    public String getVersionName() {
        return this.versionName;
    }

    public void setAppUpdateType(int i11) {
        this.appUpdateType = i11;
    }

    public void setAppUrl(String str) {
        this.appUrl = str;
    }

    public void setSize(String str) {
        this.size = str;
    }

    public void setVersionCode(int i11) {
        this.versionCode = i11;
    }

    public void setVersionLog(String str) {
        this.versionLog = str;
    }

    public void setVersionName(String str) {
        this.versionName = str;
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public AppVersionResult m73clone() {
        try {
            return (AppVersionResult) super.clone();
        } catch (CloneNotSupportedException e11) {
            e11.printStackTrace();
            return null;
        }
    }
}
