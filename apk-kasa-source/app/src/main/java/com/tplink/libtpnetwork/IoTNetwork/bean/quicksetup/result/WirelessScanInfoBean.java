package com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result;

import com.tplink.libutility.Base64TypeAdapter;
import java.io.Serializable;
import z3.b;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class WirelessScanInfoBean implements Serializable {

    @c("key_type")
    private String keyType;

    @c("signal_level")
    private int signalLevel;

    @b(Base64TypeAdapter.class)
    private String ssid;

    public String getKeyType() {
        return this.keyType;
    }

    public int getSignalLevel() {
        return this.signalLevel;
    }

    public String getSsid() {
        return this.ssid;
    }

    public void setKeyType(String str) {
        this.keyType = str;
    }

    public void setSignalLevel(int i11) {
        this.signalLevel = i11;
    }

    public void setSsid(String str) {
        this.ssid = str;
    }
}
