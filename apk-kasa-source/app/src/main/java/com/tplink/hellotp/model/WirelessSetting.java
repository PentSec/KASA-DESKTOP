package com.tplink.hellotp.model;

import android.content.Context;
import com.tplinkra.iot.devices.common.EncryptionCrypto;
import com.tplinkra.iot.devices.common.WirelessSecurity;
import d20.c;
import d20.d;
import java.io.Serializable;
import java.util.Vector;
import org.ksoap2.serialization.PropertyInfo;

/* JADX INFO: loaded from: classes3.dex */
public class WirelessSetting implements Serializable {
    private WirelessBand mBand;
    private EncryptionCrypto mEncryption;
    private String mPassword;
    private String mSSID;
    private WirelessSecurity mSecurity;

    public WirelessBand getBand() {
        return this.mBand;
    }

    public EncryptionCrypto getEncryption() {
        return this.mEncryption;
    }

    public String getPassword() {
        return this.mPassword;
    }

    public String getSSID() {
        return this.mSSID;
    }

    public WirelessSecurity getSecurity() {
        return this.mSecurity;
    }

    public c getSoapObject(Context context) {
        Vector vector = new Vector();
        Vector vector2 = new Vector();
        Class cls = PropertyInfo.STRING_CLASS;
        vector.add(new d("ssid", cls, getSSID()));
        vector.add(new d("band", cls, getBand().toString()));
        vector.add(new d("wpa_mode", cls, getSecurity().toString()));
        vector.add(new d("passphrase", cls, getPassword()));
        vector.add(new d("encryption", cls, getEncryption().toString()));
        vector2.add(new d("radius_ip", cls, ""));
        vector2.add(new d("radius_port", cls, ""));
        vector2.add(new d("radius_secret", cls, ""));
        vector.add(new d("radius_info", PropertyInfo.OBJECT_CLASS, new c(vector2)));
        return new c(vector);
    }

    public void setBand(WirelessBand wirelessBand) {
        this.mBand = wirelessBand;
    }

    public void setEncryption(EncryptionCrypto encryptionCrypto) {
        this.mEncryption = encryptionCrypto;
    }

    public void setPassword(String str) {
        this.mPassword = str;
    }

    public void setSSID(String str) {
        this.mSSID = str;
    }

    public void setSecurity(WirelessSecurity wirelessSecurity) {
        this.mSecurity = wirelessSecurity;
    }
}
