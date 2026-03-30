package com.tplink.iot.cloud.bean.share.result;

import com.tplink.iot.cloud.bean.share.common.DeviceShareUserInfo;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class DeviceShareUserInfoListResult {
    private int margin;
    private List<DeviceShareUserInfo> userList;

    public int getMargin() {
        return this.margin;
    }

    public List<DeviceShareUserInfo> getUserList() {
        return this.userList;
    }

    public void setMargin(int i11) {
        this.margin = i11;
    }

    public void setUserList(List<DeviceShareUserInfo> list) {
        this.userList = list;
    }
}
