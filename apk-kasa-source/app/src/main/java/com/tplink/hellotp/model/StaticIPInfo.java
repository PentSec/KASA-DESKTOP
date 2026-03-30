package com.tplink.hellotp.model;

import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public class StaticIPInfo implements Serializable, Cloneable {
    public String[] dns;
    public String gateway;

    /* JADX INFO: renamed from: ip, reason: collision with root package name */
    public String f21733ip;
    public String subnetMask;

    public StaticIPInfo() {
        this.dns = new String[2];
    }

    public String[] getDns() {
        return this.dns;
    }

    public String getDns0() {
        return this.dns[0];
    }

    public String getDns1() {
        return this.dns[1];
    }

    public String getGateway() {
        return this.gateway;
    }

    public String getIp() {
        return this.f21733ip;
    }

    public String getSubnetMask() {
        return this.subnetMask;
    }

    public void setDns(String[] strArr) {
        this.dns = strArr;
    }

    public void setDns0(String str) {
        this.dns[0] = str;
    }

    public void setDns1(String str) {
        this.dns[1] = str;
    }

    public void setGateway(String str) {
        this.gateway = str;
    }

    public void setIp(String str) {
        this.f21733ip = str;
    }

    public void setSubnetMask(String str) {
        this.subnetMask = str;
    }

    public StaticIPInfo(String str, String str2, String str3, String[] strArr) {
        this.f21733ip = str;
        this.subnetMask = str2;
        this.gateway = str3;
        this.dns = strArr;
    }
}
