package com.tplinkra.factory.device;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class FirmwareCapabilities {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f72681a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<String, Integer> f72682b = new HashMap();

    public Map<String, Integer> getCapabilities() {
        return this.f72682b;
    }

    public String getFirmwareVersion() {
        return this.f72681a;
    }

    public void setCapabilities(Map<String, Integer> map) {
        this.f72682b = map;
    }

    public void setFirmwareVersion(String str) {
        this.f72681a = str;
    }
}
