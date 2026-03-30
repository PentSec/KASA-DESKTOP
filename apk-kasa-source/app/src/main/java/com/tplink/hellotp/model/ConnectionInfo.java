package com.tplink.hellotp.model;

import android.content.Context;
import com.tplinkra.iot.devices.common.APInfo;
import com.tplinkra.iot.devices.common.EncryptionCrypto;
import com.tplinkra.iot.devices.common.WirelessSecurity;
import d20.c;
import d20.d;
import java.io.Serializable;
import java.util.Vector;
import org.ksoap2.serialization.PropertyInfo;
import x7.l;

/* JADX INFO: loaded from: classes3.dex */
public class ConnectionInfo implements Serializable {
    private String mSSID = null;
    private String mBSSID = null;
    private WirelessBand mBand = null;
    private WirelessSecurity mSecurity = null;
    private EncryptionCrypto mEncryption = null;
    private String mPassword = null;

    public ConnectionInfo(APInfo aPInfo) {
        populateConnectionInfo(aPInfo);
    }

    private void populateConnectionInfo(APInfo aPInfo) {
        if (aPInfo == null) {
            return;
        }
        setBSSID(aPInfo.getBSSID());
        setSSID(aPInfo.getSSID());
        setBand(aPInfo.getChannel());
        setSecurity(aPInfo.getSecurity());
        setEncryption(aPInfo.getEncryption());
    }

    private void setBand(int i11) {
        if (l.x().E(i11)) {
            setBand(WirelessBand.BAND_2G);
        } else {
            setBand(WirelessBand.BAND_5G);
        }
    }

    public String getBSSID() {
        return this.mBSSID;
    }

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
        Class cls = PropertyInfo.STRING_CLASS;
        vector.add(new d("ssid", cls, getSSID()));
        vector.add(new d("bssid", cls, getBSSID()));
        vector.add(new d("band", cls, getBand().toString()));
        vector.add(new d("wpa_mode", cls, getSecurity().toString()));
        vector.add(new d("passphrase", cls, getPassword()));
        vector.add(new d("encryption", cls, getEncryption().toString()));
        return new c(vector);
    }

    public void setBSSID(String str) {
        this.mBSSID = str;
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

    public void setBand(WirelessBand wirelessBand) {
        this.mBand = wirelessBand;
    }
}
