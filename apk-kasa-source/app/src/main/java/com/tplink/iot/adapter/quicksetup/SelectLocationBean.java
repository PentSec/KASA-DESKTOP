package com.tplink.iot.adapter.quicksetup;

import com.tplink.iot.model.iot.EnumDeviceNicknameType;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public class SelectLocationBean implements Serializable {
    private boolean isSelect;
    private EnumDeviceNicknameType location;

    public SelectLocationBean(EnumDeviceNicknameType enumDeviceNicknameType) {
        this.location = enumDeviceNicknameType;
    }

    public EnumDeviceNicknameType getLocation() {
        return this.location;
    }

    public boolean isSelect() {
        return this.isSelect;
    }

    public void setLocation(EnumDeviceNicknameType enumDeviceNicknameType) {
        this.location = enumDeviceNicknameType;
    }

    public void setSelect(boolean z11) {
        this.isSelect = z11;
    }
}
