package com.tplink.cloud.bean.ota.params;

import com.tplink.cloud.bean.ota.result.AppResourceInfo;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class AppResourceParams {
    private String accountId;
    private String appName;
    private String appPackageName;
    private List<AppResourceInfo> appResourceList;
    private String operatingSystem;
    private Integer platformVersionCode;
    private String platformVersionName;
    private String terminalId;

    public AppResourceParams() {
    }

    public String getAccountId() {
        return this.accountId;
    }

    public String getAppName() {
        return this.appName;
    }

    public String getAppPackageName() {
        return this.appPackageName;
    }

    public List<AppResourceInfo> getAppResourceList() {
        return this.appResourceList;
    }

    public String getOperatingSystem() {
        return this.operatingSystem;
    }

    public Integer getPlatformVersionCode() {
        return this.platformVersionCode;
    }

    public String getPlatformVersionName() {
        return this.platformVersionName;
    }

    public String getTerminalId() {
        return this.terminalId;
    }

    public void setAccountId(String str) {
        this.accountId = str;
    }

    public void setAppName(String str) {
        this.appName = str;
    }

    public void setAppPackageName(String str) {
        this.appPackageName = str;
    }

    public void setAppResourceList(List<AppResourceInfo> list) {
        this.appResourceList = list;
    }

    public void setOperatingSystem(String str) {
        this.operatingSystem = str;
    }

    public void setPlatformVersionCode(Integer num) {
        this.platformVersionCode = num;
    }

    public void setPlatformVersionName(String str) {
        this.platformVersionName = str;
    }

    public void setTerminalId(String str) {
        this.terminalId = str;
    }

    public AppResourceParams(List<AppResourceInfo> list, String str, String str2, String str3, String str4, String str5, Integer num, String str6) {
        this.appResourceList = list;
        this.operatingSystem = str;
        this.appPackageName = str2;
        this.platformVersionName = str3;
        this.terminalId = str4;
        this.appName = str5;
        this.platformVersionCode = num;
        this.accountId = str6;
    }
}
