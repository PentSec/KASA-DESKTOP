package com.tplink.cloud.bean.ota.result;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class AppResourceResult {
    private String appPackageName;
    private List<AppResourceInfo> appResourceList;
    private String operatingSystem;

    public String getAppPackageName() {
        return this.appPackageName;
    }

    public List<AppResourceInfo> getAppResourceList() {
        return this.appResourceList;
    }

    public String getOperatingSystem() {
        return this.operatingSystem;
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
}
