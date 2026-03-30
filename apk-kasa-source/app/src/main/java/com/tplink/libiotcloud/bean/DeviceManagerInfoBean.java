package com.tplink.libiotcloud.bean;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class DeviceManagerInfoBean implements Serializable {
    private int margin;
    private TCDeviceOwnerInfoBean ownerInfo;
    private List<TCDeviceUserInfoBean> userInfo;

    public DeviceManagerInfoBean() {
        this.userInfo = new ArrayList();
    }

    public int getMargin() {
        return this.margin;
    }

    public TCDeviceOwnerInfoBean getOwnerInfo() {
        return this.ownerInfo;
    }

    public List<TCDeviceUserInfoBean> getUserInfo() {
        return this.userInfo;
    }

    public void setMargin(int i11) {
        this.margin = i11;
    }

    public void setOwnerInfo(TCDeviceOwnerInfoBean tCDeviceOwnerInfoBean) {
        this.ownerInfo = tCDeviceOwnerInfoBean;
    }

    public void setUserInfo(List<TCDeviceUserInfoBean> list) {
        this.userInfo = list;
    }

    public DeviceManagerInfoBean(List<TCDeviceUserInfoBean> list, int i11) {
        this.userInfo = list;
        this.margin = i11;
    }

    public DeviceManagerInfoBean(TCDeviceOwnerInfoBean tCDeviceOwnerInfoBean) {
        this.ownerInfo = tCDeviceOwnerInfoBean;
        this.userInfo = new ArrayList();
    }
}
