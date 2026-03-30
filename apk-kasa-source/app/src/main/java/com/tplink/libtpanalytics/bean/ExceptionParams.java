package com.tplink.libtpanalytics.bean;

/* JADX INFO: loaded from: classes6.dex */
public class ExceptionParams {
    private String content;
    private String exceptionTime;

    public ExceptionParams(String str, String str2) {
        this.content = str;
        this.exceptionTime = str2;
    }

    public String getContent() {
        return this.content;
    }

    public String getExceptionTime() {
        return this.exceptionTime;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setExceptionTime(String str) {
        this.exceptionTime = str;
    }
}
