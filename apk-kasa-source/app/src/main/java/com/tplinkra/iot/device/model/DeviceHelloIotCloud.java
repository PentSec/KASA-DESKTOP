package com.tplinkra.iot.device.model;

import com.google.gson.j;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.Service;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class DeviceHelloIotCloud {
    private j config;
    private String configKey;
    private DeviceTelemetry deviceTelemetry;
    private EnergyMonitoring energyMonitoring;
    private j features;
    private String key;
    private List<Service> services;

    public j getConfig() {
        return this.config;
    }

    public String getConfigKey() {
        return this.configKey;
    }

    public DeviceTelemetry getDeviceTelemetry() {
        return this.deviceTelemetry;
    }

    public EnergyMonitoring getEnergyMonitoring() {
        return this.energyMonitoring;
    }

    public j getFeatures() {
        return this.features;
    }

    public String getKey() {
        return this.key;
    }

    public List<Service> getServices() {
        return this.services;
    }

    public void setConfig(j jVar) {
        this.config = jVar;
    }

    public void setConfigKey(String str) {
        this.configKey = str;
    }

    public void setDeviceTelemetry(DeviceTelemetry deviceTelemetry) {
        this.deviceTelemetry = deviceTelemetry;
    }

    public void setEnergyMonitoring(EnergyMonitoring energyMonitoring) {
        this.energyMonitoring = energyMonitoring;
    }

    public void setFeatures(j jVar) {
        this.features = jVar;
    }

    public void setKey(String str) {
        this.key = str;
    }

    public void setServices(List<Service> list) {
        this.services = list;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("{");
        if (Utils.k0(getKey())) {
            sb2.append("key : ");
            sb2.append(getKey());
        }
        if (Utils.k0(getConfigKey())) {
            sb2.append(",configKey : ");
            sb2.append(getConfigKey());
        }
        if (getServices() != null && !getServices().isEmpty()) {
            sb2.append(",services : ");
            sb2.append(getServices().toString());
        }
        if (getConfig() != null) {
            sb2.append(",config : ");
            sb2.append(getConfig());
        }
        if (getDeviceTelemetry() != null) {
            sb2.append(",deviceTelemetry : ");
            sb2.append(Utils.A0(getDeviceTelemetry()));
        }
        if (getFeatures() != null) {
            sb2.append(",features : ");
            sb2.append(Utils.A0(getFeatures()));
        }
        if (getEnergyMonitoring() != null) {
            sb2.append(",energyMonitoring : ");
            sb2.append(Utils.A0(getEnergyMonitoring()));
        }
        sb2.append("}");
        return sb2.toString();
    }
}
