package com.tplinkra.iot.devices.router.impl;

import com.tplinkra.iot.common.Response;

/* JADX INFO: loaded from: classes7.dex */
public class GetBlockedClientCountResponse extends Response {
    int blockedClientNumber;

    public int getBlockedClientNumber() {
        return this.blockedClientNumber;
    }

    public void setBlockedClientNumber(int i11) {
        this.blockedClientNumber = i11;
    }
}
