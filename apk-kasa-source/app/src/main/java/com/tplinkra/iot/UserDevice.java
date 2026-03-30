package com.tplinkra.iot;

import com.tplinkra.common.utils.Utils;

/* JADX INFO: loaded from: classes7.dex */
public class UserDevice {
    private String alias;
    private String deviceMeta;
    private String manufacturer;
    private String model;
    private String osVersion;
    private String uuid;

    public String getAlias() {
        return this.alias;
    }

    public String getDeviceMeta() {
        return this.deviceMeta;
    }

    public String getManufacturer() {
        return this.manufacturer;
    }

    public String getModel() {
        return this.model;
    }

    public String getOsVersion() {
        return this.osVersion;
    }

    public String getUuid() {
        return this.uuid;
    }

    public UserDevice mergeFrom(UserDevice userDevice) {
        String str = userDevice.manufacturer;
        if (str != null) {
            setManufacturer(str);
        }
        String str2 = userDevice.model;
        if (str2 != null) {
            setModel(str2);
        }
        String str3 = userDevice.uuid;
        if (str3 != null) {
            setUuid(str3);
        }
        String str4 = userDevice.osVersion;
        if (str4 != null) {
            setOsVersion(str4);
        }
        String str5 = userDevice.alias;
        if (str5 != null) {
            setAlias(str5);
        }
        String str6 = userDevice.deviceMeta;
        if (str6 != null) {
            setDeviceMeta(str6);
        }
        return this;
    }

    public void setAlias(String str) {
        this.alias = str;
    }

    public void setDeviceMeta(String str) {
        this.deviceMeta = str;
    }

    public void setManufacturer(String str) {
        this.manufacturer = str;
    }

    public void setModel(String str) {
        this.model = str;
    }

    public void setOsVersion(String str) {
        this.osVersion = str;
    }

    public void setUuid(String str) {
        this.uuid = str;
    }

    public String toString() {
        if (Utils.k0(getManufacturer())) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("manufacturer : ");
            sb2.append(getManufacturer());
        }
        if (Utils.k0(getModel())) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(",model : ");
            sb3.append(getModel());
        }
        if (Utils.k0(getOsVersion())) {
            StringBuilder sb4 = new StringBuilder();
            sb4.append(",osVersion : ");
            sb4.append(getOsVersion());
        }
        if (Utils.k0(getUuid())) {
            StringBuilder sb5 = new StringBuilder();
            sb5.append(",uuid : ");
            sb5.append(getUuid());
        }
        if (Utils.k0(getAlias())) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(",alias : ");
            sb6.append(getAlias());
        }
        if (Utils.k0(getDeviceMeta())) {
            StringBuilder sb7 = new StringBuilder();
            sb7.append(",deviceMeta : ");
            sb7.append(getDeviceMeta());
        }
        return super.toString();
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public UserDevice m128clone() {
        return new UserDevice().mergeFrom(this);
    }
}
