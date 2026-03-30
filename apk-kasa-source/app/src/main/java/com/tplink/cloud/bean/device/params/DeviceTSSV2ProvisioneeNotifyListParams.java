package com.tplink.cloud.bean.device.params;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DeviceTSSV2ProvisioneeNotifyListParams {
    private List<DeviceTSSV2ProvisioneeNotifyParams> provisionees;

    public DeviceTSSV2ProvisioneeNotifyListParams() {
    }

    public List<DeviceTSSV2ProvisioneeNotifyParams> getProvisionees() {
        return this.provisionees;
    }

    public void setProvisionees(List<DeviceTSSV2ProvisioneeNotifyParams> list) {
        this.provisionees = list;
    }

    public DeviceTSSV2ProvisioneeNotifyListParams(List<DeviceTSSV2ProvisioneeNotifyParams> list) {
        this.provisionees = list;
    }
}
