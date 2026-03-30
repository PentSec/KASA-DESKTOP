package com.tplinkra.iot;

import com.tplinkra.common.utils.Utils;

/* JADX INFO: loaded from: classes7.dex */
public class App {
    private String appClientId;
    private String appName;
    private String appPackageName;
    private String appType;
    private String appVersion;
    private String lastAppVersion;

    public String getAppClientId() {
        return this.appClientId;
    }

    public String getAppName() {
        return this.appName;
    }

    public String getAppPackageName() {
        return this.appPackageName;
    }

    public String getAppType() {
        return this.appType;
    }

    public String getAppVersion() {
        return this.appVersion;
    }

    public String getLastAppVersion() {
        return this.lastAppVersion;
    }

    public App mergeFrom(App app) {
        String str = app.appName;
        if (str != null) {
            setAppName(str);
        }
        String str2 = app.appType;
        if (str2 != null) {
            setAppType(str2);
        }
        String str3 = app.appVersion;
        if (str3 != null) {
            setAppVersion(str3);
        }
        String str4 = app.appPackageName;
        if (str4 != null) {
            setAppPackageName(str4);
        }
        if (app.appClientId != null) {
            setAppClientId(app.getAppClientId());
        }
        if (app.lastAppVersion != null) {
            setLastAppVersion(app.getLastAppVersion());
        }
        return this;
    }

    public void setAppClientId(String str) {
        this.appClientId = str;
    }

    public void setAppName(String str) {
        this.appName = str;
    }

    public void setAppPackageName(String str) {
        this.appPackageName = str;
    }

    public void setAppType(String str) {
        this.appType = str;
    }

    public void setAppVersion(String str) {
        this.appVersion = str;
    }

    public void setLastAppVersion(String str) {
        this.lastAppVersion = str;
    }

    public String toString() {
        if (Utils.k0(getAppName())) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("appName : ");
            sb2.append(getAppName());
        }
        if (Utils.k0(getAppType())) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(",appType : ");
            sb3.append(getAppType());
        }
        if (Utils.k0(getAppVersion())) {
            StringBuilder sb4 = new StringBuilder();
            sb4.append(",appVersion : ");
            sb4.append(getAppVersion());
        }
        if (Utils.k0(getAppPackageName())) {
            StringBuilder sb5 = new StringBuilder();
            sb5.append(",appPackageName : ");
            sb5.append(getAppPackageName());
        }
        if (Utils.k0(getAppClientId())) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(", appClientId :");
            sb6.append(getAppClientId());
        }
        if (Utils.k0(getLastAppVersion())) {
            StringBuilder sb7 = new StringBuilder();
            sb7.append(", lastAppVersion :");
            sb7.append(getLastAppVersion());
        }
        return super.toString();
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public App m126clone() {
        return new App().mergeFrom(this);
    }
}
