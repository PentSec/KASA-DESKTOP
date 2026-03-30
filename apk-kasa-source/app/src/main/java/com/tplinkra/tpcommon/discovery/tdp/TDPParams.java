package com.tplinkra.tpcommon.discovery.tdp;

/* JADX INFO: loaded from: classes7.dex */
public class TDPParams<T> {
    private int count;
    private int endWaitTimeout;
    private int interval;
    private String requestData;
    private Class<T> responseClazz;
    private String serverIP;
    private int serverPort;
    private byte version;

    public TDPParams(Class<T> cls) {
        this.version = (byte) 2;
        this.serverIP = "255.255.255.255";
        this.serverPort = TDPDefine.TDP_SERVER_PORT;
        this.count = 8;
        this.interval = 300;
        this.endWaitTimeout = TDPDefine.TDP_BROADCAST_DEFAULT_END_WAIT_TIMEOUT_MILLIS;
        this.responseClazz = cls;
    }

    public int getCount() {
        return this.count;
    }

    public int getEndWaitTimeout() {
        return this.endWaitTimeout;
    }

    public int getInterval() {
        return this.interval;
    }

    public String getRequestData() {
        return this.requestData;
    }

    public Class<T> getResponseClazz() {
        return this.responseClazz;
    }

    public String getServerIP() {
        return this.serverIP;
    }

    public int getServerPort() {
        return this.serverPort;
    }

    public byte getVersion() {
        return this.version;
    }

    public void setCount(int i11) {
        this.count = i11;
    }

    public void setEndWaitTimeout(int i11) {
        this.endWaitTimeout = i11;
    }

    public void setInterval(int i11) {
        this.interval = i11;
    }

    public void setRequestData(String str) {
        this.requestData = str;
    }

    public void setResponseClazz(Class<T> cls) {
        this.responseClazz = cls;
    }

    public void setServerIP(String str) {
        this.serverIP = str;
    }

    public void setServerPort(int i11) {
        this.serverPort = i11;
    }

    public void setVersion(byte b11) {
        this.version = b11;
    }

    public TDPParams(byte b11, Class<T> cls) {
        this.serverIP = "255.255.255.255";
        this.serverPort = TDPDefine.TDP_SERVER_PORT;
        this.count = 8;
        this.interval = 300;
        this.endWaitTimeout = TDPDefine.TDP_BROADCAST_DEFAULT_END_WAIT_TIMEOUT_MILLIS;
        this.version = b11;
        this.responseClazz = cls;
    }

    public TDPParams(byte b11, Class<T> cls, String str) {
        this(b11, cls);
        this.serverIP = str;
    }

    public TDPParams(byte b11, Class<T> cls, String str, int i11, int i12, int i13) {
        this(b11, cls, str);
        this.count = i11;
        this.interval = i12;
        this.endWaitTimeout = i13;
    }
}
