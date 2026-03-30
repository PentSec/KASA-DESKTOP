package com.tplinkra.iot.authentication.model;

import com.google.gson.j;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.App;
import com.tplinkra.iot.Service;
import com.tplinkra.iot.UserDevice;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class AppHelloIotCloud {
    private App app;
    private String appType;
    private j config;
    private Long createdOn;
    private String description;
    private UserDevice device;
    private String email;
    private String locale;
    private List<Service> services;
    private Long syncedOn;
    private String terminalId;
    private Long updatedOn;

    public App getApp() {
        return this.app;
    }

    public String getAppType() {
        return this.appType;
    }

    public j getConfig() {
        return this.config;
    }

    public Long getCreatedOn() {
        return this.createdOn;
    }

    public String getDescription() {
        return this.description;
    }

    public UserDevice getDevice() {
        return this.device;
    }

    public String getEmail() {
        return this.email;
    }

    public String getLocale() {
        return this.locale;
    }

    public List<Service> getServices() {
        return this.services;
    }

    public Long getSyncedOn() {
        return this.syncedOn;
    }

    public String getTerminalId() {
        return this.terminalId;
    }

    public Long getUpdatedOn() {
        return this.updatedOn;
    }

    public void setApp(App app) {
        this.app = app;
    }

    public void setAppType(String str) {
        this.appType = str;
    }

    public void setConfig(j jVar) {
        this.config = jVar;
    }

    public void setCreatedOn(Long l11) {
        this.createdOn = l11;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public void setDevice(UserDevice userDevice) {
        this.device = userDevice;
    }

    public void setEmail(String str) {
        this.email = str;
    }

    public void setLocale(String str) {
        this.locale = str;
    }

    public void setServices(List<Service> list) {
        this.services = list;
    }

    public void setSyncedOn(Long l11) {
        this.syncedOn = l11;
    }

    public void setTerminalId(String str) {
        this.terminalId = str;
    }

    public void setUpdatedOn(Long l11) {
        this.updatedOn = l11;
    }

    public String toString() {
        if (Utils.k0(getAppType())) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("appType : ");
            sb2.append(getAppType());
        }
        if (getSyncedOn() != null) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append("syncedOn : ");
            sb3.append(getSyncedOn());
        }
        if (Utils.k0(getDescription())) {
            StringBuilder sb4 = new StringBuilder();
            sb4.append(",description : ");
            sb4.append(getDescription());
        }
        if (Utils.k0(getTerminalId())) {
            StringBuilder sb5 = new StringBuilder();
            sb5.append(",terminalId : ");
            sb5.append(getTerminalId());
        }
        if (Utils.k0(getEmail())) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(",email : ");
            sb6.append(getEmail());
        }
        if (Utils.k0(getLocale())) {
            StringBuilder sb7 = new StringBuilder();
            sb7.append(",locale : ");
            sb7.append(getLocale());
        }
        if (getDevice() != null) {
            StringBuilder sb8 = new StringBuilder();
            sb8.append(",device : ");
            sb8.append(getDevice().toString());
        }
        if (getApp() != null) {
            StringBuilder sb9 = new StringBuilder();
            sb9.append(",app : ");
            sb9.append(getApp().toString());
        }
        if (getServices() != null) {
            StringBuilder sb10 = new StringBuilder();
            sb10.append(",services : ");
            sb10.append(getServices().toString());
        }
        if (getConfig() != null) {
            StringBuilder sb11 = new StringBuilder();
            sb11.append(",config : ");
            sb11.append(getConfig());
        }
        if (getCreatedOn() != null) {
            StringBuilder sb12 = new StringBuilder();
            sb12.append(",createdOn : ");
            sb12.append(getCreatedOn());
        }
        if (getUpdatedOn() != null) {
            StringBuilder sb13 = new StringBuilder();
            sb13.append(",updatedOn : ");
            sb13.append(getUpdatedOn());
        }
        return super.toString();
    }
}
