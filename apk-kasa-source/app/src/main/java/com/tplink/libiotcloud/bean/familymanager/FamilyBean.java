package com.tplink.libiotcloud.bean.familymanager;

import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public class FamilyBean {
    private int mDeviceCount;
    private String mFamilyId;
    private String mFamilyName;
    private boolean mIsDefault;
    private List<RoomBean> mRoomList;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.mFamilyId, ((FamilyBean) obj).mFamilyId);
    }

    public boolean getDefault() {
        return this.mIsDefault;
    }

    public int getDeviceCount() {
        return this.mDeviceCount;
    }

    public String getFamilyId() {
        return this.mFamilyId;
    }

    public String getFamilyName() {
        return this.mFamilyName;
    }

    public List<RoomBean> getRoomList() {
        return this.mRoomList;
    }

    public int hashCode() {
        String str = this.mFamilyId;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public void setDeviceCount(int i11) {
        this.mDeviceCount = i11;
    }

    public void setFamilyId(String str) {
        this.mFamilyId = str;
    }

    public void setFamilyName(String str) {
        this.mFamilyName = str;
    }

    public void setIsDefault(boolean z11) {
        this.mIsDefault = z11;
    }

    public void setRoomList(List<RoomBean> list) {
        this.mRoomList = list;
    }
}
