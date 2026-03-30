package com.tplinkra.appsetting.impl;

import com.tplinkra.appsetting.model.AppSetting;
import com.tplinkra.iot.common.Response;

/* JADX INFO: loaded from: classes4.dex */
public class RetrieveAppSettingResponse extends Response {
    private AppSetting appSetting;

    public AppSetting getAppSetting() {
        return this.appSetting;
    }

    public void setAppSetting(AppSetting appSetting) {
        this.appSetting = appSetting;
    }
}
