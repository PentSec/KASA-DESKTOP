package com.tplinkra.iot.authentication.impl;

import com.tplinkra.iot.authentication.model.AccountSetting;
import com.tplinkra.iot.common.Response;

/* JADX INFO: loaded from: classes7.dex */
public class RetrieveAccountSettingResponse extends Response {
    private AccountSetting accountSetting;

    public AccountSetting getAccountSetting() {
        return this.accountSetting;
    }

    public void setAccountSetting(AccountSetting accountSetting) {
        this.accountSetting = accountSetting;
    }
}
