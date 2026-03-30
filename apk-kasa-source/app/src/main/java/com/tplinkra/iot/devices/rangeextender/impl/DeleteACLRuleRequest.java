package com.tplinkra.iot.devices.rangeextender.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.rangeextender.AbstractRangeExtender;
import com.tplinkra.iot.devices.rangeextender.model.AccessControlMode;

/* JADX INFO: loaded from: classes7.dex */
public class DeleteACLRuleRequest extends Request {
    private String macAddress;
    private AccessControlMode type;

    public String getMacAddress() {
        return this.macAddress;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractRangeExtender.deleteACLRule;
    }

    public AccessControlMode getType() {
        return this.type;
    }

    public void setMacAddress(String str) {
        this.macAddress = str;
    }

    public void setType(AccessControlMode accessControlMode) {
        this.type = accessControlMode;
    }
}
