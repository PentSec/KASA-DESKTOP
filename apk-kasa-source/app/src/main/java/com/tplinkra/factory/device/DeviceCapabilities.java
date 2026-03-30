package com.tplinkra.factory.device;

import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.Utils;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public class DeviceCapabilities {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final SDKLogger f72663h = SDKLogger.v(DeviceCapabilities.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f72664a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f72665b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f72666c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f72667d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f72668e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Map<String, FirmwareCapabilities> f72669f = new LinkedHashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private FirmwareCapabilities f72670g;

    public Set<String> a(String str) {
        FirmwareCapabilities firmwareCapabilities;
        return (Utils.h0(str) || (firmwareCapabilities = this.f72669f.get(str)) == null) ? this.f72670g.getCapabilities().keySet() : firmwareCapabilities.getCapabilities().keySet();
    }

    public Set<String> getCapabilities() {
        return a(null);
    }

    public String getCapabilitiesUrl() {
        return this.f72668e;
    }

    public String getDeviceType() {
        return this.f72664a;
    }

    public Map<String, FirmwareCapabilities> getFirmwareCapabilities() {
        return this.f72669f;
    }

    public FirmwareCapabilities getLatest() {
        return this.f72670g;
    }

    public String getLatestVersion() {
        return this.f72667d;
    }

    public String getModel() {
        return this.f72666c;
    }

    public String getName() {
        return this.f72665b;
    }

    public void setCapabilitiesUrl(String str) {
        this.f72668e = str;
    }

    public void setDeviceType(String str) {
        this.f72664a = str;
    }

    public void setFirmwareCapabilities(Map<String, FirmwareCapabilities> map) {
        this.f72669f = map;
    }

    public void setLatest(FirmwareCapabilities firmwareCapabilities) {
        this.f72670g = firmwareCapabilities;
    }

    public void setLatestVersion(String str) {
        this.f72667d = str;
    }

    public void setModel(String str) {
        this.f72666c = str;
    }

    public void setName(String str) {
        this.f72665b = str;
    }
}
