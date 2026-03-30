package com.tplink.iot.dailysummary.network.bean.result;

/* JADX INFO: loaded from: classes4.dex */
public class SummarySupportResult {
    private Boolean deviceSupport;
    private Boolean deviceUpgrade;
    private Boolean summaryFeatureEnable;
    private Boolean summaryInit;
    private int summaryPrivacyStatus;

    public Boolean getDeviceSupport() {
        return this.deviceSupport;
    }

    public Boolean getDeviceUpgrade() {
        return this.deviceUpgrade;
    }

    public Boolean getSummaryFeatureEnable() {
        return this.summaryFeatureEnable;
    }

    public Boolean getSummaryInit() {
        return this.summaryInit;
    }

    public int getSummaryPrivacyStatus() {
        return this.summaryPrivacyStatus;
    }

    public void setDeviceSupport(Boolean bool) {
        this.deviceSupport = bool;
    }

    public void setDeviceUpgrade(Boolean bool) {
        this.deviceUpgrade = bool;
    }

    public void setSummaryFeatureEnable(Boolean bool) {
        this.summaryFeatureEnable = bool;
    }

    public void setSummaryInit(Boolean bool) {
        this.summaryInit = bool;
    }

    public void setSummaryPrivacyStatus(int i11) {
        this.summaryPrivacyStatus = i11;
    }

    public String toString() {
        return "SummarySupportResult{summaryFeatureEnable=" + this.summaryFeatureEnable + ", deviceSupport=" + this.deviceSupport + ", deviceUpgrade=" + this.deviceUpgrade + ", summaryPrivacyStatus=" + this.summaryPrivacyStatus + ", summaryInit=" + this.summaryInit + '}';
    }
}
