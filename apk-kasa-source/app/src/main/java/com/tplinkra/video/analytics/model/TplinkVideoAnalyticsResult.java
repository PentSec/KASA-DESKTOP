package com.tplinkra.video.analytics.model;

/* JADX INFO: loaded from: classes7.dex */
public class TplinkVideoAnalyticsResult {
    private TplinkAnalyticResult analyticResult;
    private String code;
    private String message;
    private String status;

    public TplinkAnalyticResult getAnalyticResult() {
        return this.analyticResult;
    }

    public String getCode() {
        return this.code;
    }

    public String getMessage() {
        return this.message;
    }

    public String getStatus() {
        return this.status;
    }

    public void setAnalyticResult(TplinkAnalyticResult tplinkAnalyticResult) {
        this.analyticResult = tplinkAnalyticResult;
    }

    public void setCode(String str) {
        this.code = str;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public void setStatus(String str) {
        this.status = str;
    }
}
