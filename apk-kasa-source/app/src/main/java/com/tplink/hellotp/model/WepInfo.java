package com.tplink.hellotp.model;

import android.content.Context;
import d20.c;
import d20.d;
import java.io.Serializable;
import java.util.Vector;
import org.ksoap2.serialization.PropertyInfo;

/* JADX INFO: loaded from: classes3.dex */
public class WepInfo implements Serializable {
    private String mSSID = null;
    private String mBSSID = null;
    private WirelessBand mBand = null;
    private int mWepIndex = 0;
    private String mPassphrase = null;

    public String getBSSID() {
        return this.mBSSID;
    }

    public WirelessBand getBand() {
        return this.mBand;
    }

    public String getPassphrase() {
        return this.mPassphrase;
    }

    public String getSSID() {
        return this.mSSID;
    }

    public c getSoapObject(Context context) {
        Vector vector = new Vector();
        Class cls = PropertyInfo.STRING_CLASS;
        vector.add(new d("ssid", cls, getSSID()));
        if (getBSSID() != null) {
            vector.add(new d("bssid", cls, getBSSID()));
        }
        vector.add(new d("band", cls, getBand().toString()));
        vector.add(new d("key_index", cls, "WEP_INDEX_" + getWepIndex()));
        vector.add(new d("passphrase", cls, getPassphrase()));
        return new c(vector);
    }

    public int getWepIndex() {
        return this.mWepIndex;
    }

    public void setBSSID(String str) {
        this.mBSSID = str;
    }

    public void setBand(WirelessBand wirelessBand) {
        this.mBand = wirelessBand;
    }

    public void setPassphrase(String str) {
        this.mPassphrase = str;
    }

    public void setSSID(String str) {
        this.mSSID = str;
    }

    public void setWepIndex(int i11) {
        this.mWepIndex = i11;
    }
}
