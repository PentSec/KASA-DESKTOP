package com.tplinkra.appsetting.impl;

import com.tplinkra.appsetting.AbstractAppSetting;
import com.tplinkra.iot.common.ListingRequest;

/* JADX INFO: loaded from: classes4.dex */
public class ListAppSettingsRequest extends ListingRequest {
    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractAppSetting.listAppSettings;
    }
}
