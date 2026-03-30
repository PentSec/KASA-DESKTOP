package com.tplinkra.iot.device.impl;

import com.google.gson.j;
import com.tplinkra.iot.Service;
import com.tplinkra.iot.authentication.model.Account;
import com.tplinkra.iot.authentication.model.RedirectEndpoint;
import com.tplinkra.iot.common.Response;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.device.model.DeviceTelemetry;
import com.tplinkra.iot.device.model.EnergyMonitoring;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class HelloIotCloudResponse extends Response {
    private Account account;
    private j config;

    @Deprecated
    private String countryCode;
    private DeviceContextImpl device;
    private DeviceTelemetry deviceTelemetry;
    private EnergyMonitoring energyMonitoring;
    private j features;
    private RedirectEndpoint redirectTo;
    private List<Service> services;
    private String terminalId;

    public static final class HelloIotCloudResponseBuilder {
        private Account account;
        private j config;
        private String countryCode;
        private DeviceContextImpl device;
        private DeviceTelemetry deviceTelemetry;
        private EnergyMonitoring energyMonitoring;
        private j features;
        private RedirectEndpoint redirectTo;
        private List<Service> services;
        private String terminalId;

        public static HelloIotCloudResponseBuilder aHelloIotCloudResponse() {
            return new HelloIotCloudResponseBuilder();
        }

        public HelloIotCloudResponseBuilder account(Account account) {
            this.account = account;
            return this;
        }

        public HelloIotCloudResponse build() {
            HelloIotCloudResponse helloIotCloudResponse = new HelloIotCloudResponse();
            helloIotCloudResponse.setTerminalId(this.terminalId);
            helloIotCloudResponse.setAccount(this.account);
            helloIotCloudResponse.setServices(this.services);
            helloIotCloudResponse.setConfig(this.config);
            helloIotCloudResponse.setDevice(this.device);
            helloIotCloudResponse.setCountryCode(this.countryCode);
            helloIotCloudResponse.setDeviceTelemetry(this.deviceTelemetry);
            helloIotCloudResponse.setEnergyMonitoring(this.energyMonitoring);
            helloIotCloudResponse.setRedirectTo(this.redirectTo);
            helloIotCloudResponse.setFeatures(this.features);
            return helloIotCloudResponse;
        }

        public HelloIotCloudResponseBuilder config(j jVar) {
            this.config = jVar;
            return this;
        }

        public HelloIotCloudResponseBuilder countryCode(String str) {
            this.countryCode = str;
            return this;
        }

        public HelloIotCloudResponseBuilder device(DeviceContextImpl deviceContextImpl) {
            this.device = deviceContextImpl;
            return this;
        }

        public HelloIotCloudResponseBuilder deviceTelemetry(DeviceTelemetry deviceTelemetry) {
            this.deviceTelemetry = deviceTelemetry;
            return this;
        }

        public HelloIotCloudResponseBuilder energyMonitoring(EnergyMonitoring energyMonitoring) {
            this.energyMonitoring = energyMonitoring;
            return this;
        }

        public j getFeatures() {
            return this.features;
        }

        public HelloIotCloudResponseBuilder redirectTo(RedirectEndpoint redirectEndpoint) {
            this.redirectTo = redirectEndpoint;
            return this;
        }

        public HelloIotCloudResponseBuilder services(List<Service> list) {
            this.services = list;
            return this;
        }

        public void setFeatures(j jVar) {
            this.features = jVar;
        }

        public HelloIotCloudResponseBuilder terminalId(String str) {
            this.terminalId = str;
            return this;
        }

        private HelloIotCloudResponseBuilder() {
        }
    }

    public static HelloIotCloudResponseBuilder builder() {
        return new HelloIotCloudResponseBuilder();
    }

    public Account getAccount() {
        return this.account;
    }

    public j getConfig() {
        return this.config;
    }

    @Deprecated
    public String getCountryCode() {
        return this.countryCode;
    }

    public DeviceContextImpl getDevice() {
        return this.device;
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

    public RedirectEndpoint getRedirectTo() {
        return this.redirectTo;
    }

    public List<Service> getServices() {
        return this.services;
    }

    public String getTerminalId() {
        return this.terminalId;
    }

    public void setAccount(Account account) {
        this.account = account;
    }

    public void setConfig(j jVar) {
        this.config = jVar;
    }

    @Deprecated
    public void setCountryCode(String str) {
        this.countryCode = str;
    }

    public void setDevice(DeviceContextImpl deviceContextImpl) {
        this.device = deviceContextImpl;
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

    public void setRedirectTo(RedirectEndpoint redirectEndpoint) {
        this.redirectTo = redirectEndpoint;
    }

    public void setServices(List<Service> list) {
        this.services = list;
    }

    public void setTerminalId(String str) {
        this.terminalId = str;
    }
}
