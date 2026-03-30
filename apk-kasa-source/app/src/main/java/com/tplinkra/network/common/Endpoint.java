package com.tplinkra.network.common;

import com.tplink.libtpmediastatistics.SSLClient;

/* JADX INFO: loaded from: classes7.dex */
public class Endpoint {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f73320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Integer f73321b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Integer f73322c;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || (obj instanceof Endpoint)) {
            return false;
        }
        Endpoint endpoint = (Endpoint) obj;
        if (endpoint.getAddress() == null || getAddress() == null || (!(endpoint.getAddress() == null || endpoint.getAddress().equals(getAddress())) || endpoint.getPort() == null || getPort() == null)) {
            return false;
        }
        return endpoint.getPort() == null || endpoint.getPort().equals(getPort());
    }

    public String getAddress() {
        return this.f73320a;
    }

    public Integer getPort() {
        return this.f73321b;
    }

    public Integer getTimeout() {
        return this.f73322c;
    }

    public void setAddress(String str) {
        this.f73320a = str;
    }

    public void setPort(Integer num) {
        this.f73321b = num;
    }

    public void setTimeout(Integer num) {
        this.f73322c = num;
    }

    public String toString() {
        return this.f73320a + SSLClient.COLON + this.f73321b;
    }
}
