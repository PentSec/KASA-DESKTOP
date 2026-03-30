package com.tplink.libiotcloud.bean.familymanager;

import com.tplink.libutility.enumerate.EnumDeviceType;

/* JADX INFO: loaded from: classes6.dex */
public class DeviceBean {
    private String mAvatarUrl;
    private String mDeviceId;
    private String mDeviceModel;
    private String mDeviceName;
    private String mDeviceType;
    private String mFamilyId;
    private String mRoomId;
    private String mRoomName;
    private String mSpecs;

    public String getAvatarUrl() {
        return this.mAvatarUrl;
    }

    public String getDeviceId() {
        return this.mDeviceId;
    }

    public String getDeviceModel() {
        return this.mDeviceModel;
    }

    public String getDeviceName() {
        return this.mDeviceName;
    }

    public String getDeviceType() {
        return this.mDeviceType;
    }

    public String getFamilyId() {
        return this.mFamilyId;
    }

    public String getRoomId() {
        return this.mRoomId;
    }

    public String getRoomName() {
        return this.mRoomName;
    }

    public String getSpecs() {
        return this.mSpecs;
    }

    public boolean isKasaSrOrReDevice() {
        String str = this.mDeviceType;
        return str != null && (str.equals(EnumDeviceType.KASA_SMART_ROUTER.getDeviceType()) || this.mDeviceType.equals(EnumDeviceType.KASA_RE_PLUG.getDeviceType()) || this.mDeviceType.equals(EnumDeviceType.KASA_RANGE_EXTENDER.getDeviceType()));
    }

    public void setAvatarUrl(String str) {
        this.mAvatarUrl = str;
    }

    public void setDeviceId(String str) {
        this.mDeviceId = str;
    }

    public void setDeviceModel(String str) {
        this.mDeviceModel = str;
    }

    public void setDeviceName(String str) {
        this.mDeviceName = str;
    }

    public void setDeviceType(String str) {
        this.mDeviceType = str;
    }

    public void setFamilyId(String str) {
        this.mFamilyId = str;
    }

    public void setRoomId(String str) {
        this.mRoomId = str;
    }

    public void setRoomName(String str) {
        this.mRoomName = str;
    }

    public void setSpecs(String str) {
        this.mSpecs = str;
    }
}
