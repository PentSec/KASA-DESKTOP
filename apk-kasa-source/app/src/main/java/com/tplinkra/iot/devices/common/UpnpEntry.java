package com.tplinkra.iot.devices.common;

/* JADX INFO: loaded from: classes7.dex */
public class UpnpEntry {
    private String desc;
    private int extPort;
    private int innerPort;
    private String ipaddr;
    private String proto;
    private boolean status;

    public String getDesc() {
        return this.desc;
    }

    public int getExtPort() {
        return this.extPort;
    }

    public int getInnerPort() {
        return this.innerPort;
    }

    public String getIpaddr() {
        return this.ipaddr;
    }

    public String getProto() {
        return this.proto;
    }

    public boolean isStatus() {
        return this.status;
    }

    public void setDesc(String str) {
        this.desc = str;
    }

    public void setExtPort(int i11) {
        this.extPort = i11;
    }

    public void setInnerPort(int i11) {
        this.innerPort = i11;
    }

    public void setIpaddr(String str) {
        this.ipaddr = str;
    }

    public void setProto(String str) {
        this.proto = str;
    }

    public void setStatus(boolean z11) {
        this.status = z11;
    }
}
