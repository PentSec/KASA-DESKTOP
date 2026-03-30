package com.tplink.iot.cloud.bean.share.params;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class DeviceUsersParams {
    private boolean isSubThing;
    private String ownerAccount;
    private List<UserAccountBean> userAccountList;

    public DeviceUsersParams() {
    }

    public String getOwnerAccount() {
        return this.ownerAccount;
    }

    public List<UserAccountBean> getUserAccountList() {
        return this.userAccountList;
    }

    public boolean isSubThing() {
        return this.isSubThing;
    }

    public void setOwnerAccount(String str) {
        this.ownerAccount = str;
    }

    public void setSubThing(boolean z11) {
        this.isSubThing = z11;
    }

    public void setUserAccountList(List<UserAccountBean> list) {
        this.userAccountList = list;
    }

    public DeviceUsersParams(String str, List<UserAccountBean> list, boolean z11) {
        this.ownerAccount = str;
        this.userAccountList = list;
        this.isSubThing = z11;
    }
}
