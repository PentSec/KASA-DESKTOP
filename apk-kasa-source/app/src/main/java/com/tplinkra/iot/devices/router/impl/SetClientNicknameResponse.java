package com.tplinkra.iot.devices.router.impl;

import com.tplinkra.iot.common.Response;

/* JADX INFO: loaded from: classes7.dex */
public class SetClientNicknameResponse extends Response {
    SetNickNameErrorStatus setNickNameErrorStatus;

    public SetNickNameErrorStatus getSetNickNameErrorStatus() {
        return this.setNickNameErrorStatus;
    }

    public void setSetNickNameErrorStatus(SetNickNameErrorStatus setNickNameErrorStatus) {
        this.setNickNameErrorStatus = setNickNameErrorStatus;
    }
}
