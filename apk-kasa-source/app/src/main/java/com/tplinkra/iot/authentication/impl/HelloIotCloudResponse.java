package com.tplinkra.iot.authentication.impl;

import com.google.gson.j;
import com.tplinkra.iot.Service;
import com.tplinkra.iot.authentication.model.Account;
import com.tplinkra.iot.authentication.model.RedirectEndpoint;
import com.tplinkra.iot.common.Response;
import com.tplinkra.iot.context.DeviceContextImpl;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class HelloIotCloudResponse extends Response {
    private Account account;
    private j config;

    @Deprecated
    private String countryCode;
    private List<Service> services;
    private String terminalId;

    public static final class HelloIotCloudResponseBuilder {
        private Account account;
        private j config;
        private String countryCode;
        private DeviceContextImpl device;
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
            helloIotCloudResponse.setCountryCode(this.countryCode);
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

    public void setServices(List<Service> list) {
        this.services = list;
    }

    public void setTerminalId(String str) {
        this.terminalId = str;
    }
}
