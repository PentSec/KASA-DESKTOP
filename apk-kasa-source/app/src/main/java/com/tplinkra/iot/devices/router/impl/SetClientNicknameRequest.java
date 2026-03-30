package com.tplinkra.iot.devices.router.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.router.AbstractRouter;

/* JADX INFO: loaded from: classes7.dex */
public class SetClientNicknameRequest extends Request {
    String clientMacAddress;
    String nickname;

    public String getClientMacAddress() {
        return this.clientMacAddress;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractRouter.setClientNickname;
    }

    public String getNickname() {
        return this.nickname;
    }

    public void setClientMacAddress(String str) {
        this.clientMacAddress = str;
    }

    public void setNickname(String str) {
        this.nickname = str;
    }
}
