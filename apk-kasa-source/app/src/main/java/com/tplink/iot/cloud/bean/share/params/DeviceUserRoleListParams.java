package com.tplink.iot.cloud.bean.share.params;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class DeviceUserRoleListParams {
    private List<DeviceUserRoleParams> things;
    private String userAccount;

    public DeviceUserRoleListParams() {
    }

    public List<DeviceUserRoleParams> getThings() {
        return this.things;
    }

    public String getUserAccount() {
        return this.userAccount;
    }

    public void setThings(List<DeviceUserRoleParams> list) {
        this.things = list;
    }

    public void setUserAccount(String str) {
        this.userAccount = str;
    }

    public DeviceUserRoleListParams(String str, List<DeviceUserRoleParams> list) {
        this.userAccount = str;
        this.things = list;
    }
}
