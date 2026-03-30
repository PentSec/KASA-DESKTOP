package com.tplink.libtapocameranetwork.bean;

import java.io.Serializable;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class CameraAvatarInfo implements Cloneable, Serializable {

    @c("avatarName")
    private String avatarName;

    @c("deviceAvatarRemoteUrl")
    private String avatarRemoteUrl;

    @c("isDefaultAvatarName")
    private Boolean isAvatarDefault;

    @c("isAvatarNameModified")
    private Boolean isAvatarNameModified;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CameraAvatarInfo)) {
            return false;
        }
        CameraAvatarInfo cameraAvatarInfo = (CameraAvatarInfo) obj;
        return this.avatarRemoteUrl.equals(cameraAvatarInfo.avatarRemoteUrl) && this.isAvatarDefault == cameraAvatarInfo.isAvatarDefault && this.avatarName.equals(cameraAvatarInfo.avatarName) && this.isAvatarNameModified.equals(cameraAvatarInfo.isAvatarNameModified);
    }

    public Boolean getAvatarDefault() {
        return this.isAvatarDefault;
    }

    public String getAvatarName() {
        return this.avatarName;
    }

    public Boolean getAvatarNameModified() {
        return this.isAvatarNameModified;
    }

    public String getAvatarRemoteUrl() {
        return this.avatarRemoteUrl;
    }

    public int hashCode() {
        String str = this.avatarRemoteUrl;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        Boolean bool = this.isAvatarDefault;
        int iHashCode2 = (iHashCode + (bool != null ? bool.hashCode() : 0)) * 31;
        String str2 = this.avatarName;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        Boolean bool2 = this.isAvatarNameModified;
        return iHashCode3 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public void setAvatarDefault(Boolean bool) {
        this.isAvatarDefault = bool;
    }

    public void setAvatarName(String str) {
        this.avatarName = str;
    }

    public void setAvatarNameModified(Boolean bool) {
        this.isAvatarNameModified = bool;
    }

    public void setAvatarRemoteUrl(String str) {
        this.avatarRemoteUrl = str;
    }

    public String toString() {
        return "DeviceState{, avatarRemoteUrl='" + this.avatarRemoteUrl + "', isAvatarDefault='" + this.isAvatarDefault + "', avatarName='" + this.avatarName + "', isAvatarNameModified='" + this.isAvatarNameModified + "'}";
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public CameraAvatarInfo m92clone() {
        CameraAvatarInfo cameraAvatarInfo = new CameraAvatarInfo();
        cameraAvatarInfo.avatarRemoteUrl = this.avatarRemoteUrl;
        cameraAvatarInfo.avatarName = this.avatarName;
        cameraAvatarInfo.isAvatarDefault = this.isAvatarDefault;
        cameraAvatarInfo.isAvatarNameModified = this.isAvatarNameModified;
        return cameraAvatarInfo;
    }
}
