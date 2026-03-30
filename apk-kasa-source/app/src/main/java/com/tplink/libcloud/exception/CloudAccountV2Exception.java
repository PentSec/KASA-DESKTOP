package com.tplink.libcloud.exception;

import com.tplink.cloud.bean.account.result.LoginV2Result;
import com.tplink.cloud.define.CloudException;

/* JADX INFO: loaded from: classes6.dex */
public class CloudAccountV2Exception extends CloudException {
    private LoginV2Result loginV2Result;

    public CloudAccountV2Exception(LoginV2Result loginV2Result) {
        setErrCode(0);
        this.loginV2Result = loginV2Result;
    }

    public LoginV2Result getLoginV2Result() {
        return this.loginV2Result;
    }

    public void setLoginV2Result(LoginV2Result loginV2Result) {
        this.loginV2Result = loginV2Result;
    }
}
