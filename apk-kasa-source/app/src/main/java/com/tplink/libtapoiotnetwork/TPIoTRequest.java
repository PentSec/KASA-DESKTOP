package com.tplink.libtapoiotnetwork;

/* JADX INFO: loaded from: classes6.dex */
public class TPIoTRequest<T> {
    private String method;
    private T params;
    private transient long requestID;
    private long requestTimeMils;
    private String terminalUUID;

    public String getMethod() {
        return this.method;
    }

    public T getParams() {
        return this.params;
    }

    public long getRequestID() {
        return this.requestID;
    }

    public long getRequestTimeMils() {
        return this.requestTimeMils;
    }

    public String getTerminalUUID() {
        return this.terminalUUID;
    }

    public void setMethod(String str) {
        this.method = str;
    }

    public void setParams(T t11) {
        this.params = t11;
    }

    public void setRequestID(long j11) {
        this.requestID = j11;
    }

    public void setRequestTimeMils(long j11) {
        this.requestTimeMils = j11;
    }

    public void setTerminalUUID(String str) {
        this.terminalUUID = str;
    }
}
