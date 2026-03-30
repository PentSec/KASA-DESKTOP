package com.tplink.hellotp.model;

import com.tplinkra.iot.devices.common.EncryptionCrypto;
import com.tplinkra.iot.devices.common.WirelessSecurity;

/* JADX INFO: loaded from: classes3.dex */
public class DownlinkInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WirelessBand f21635a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f21636b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private WirelessSecurity f21637c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private EncryptionCrypto f21638d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f21639e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f21640f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f21641g = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f21642h = null;

    public String getBSSID() {
        return this.f21640f;
    }

    public WirelessBand getBand() {
        return this.f21635a;
    }

    public int getChannel() {
        return this.f21641g;
    }

    public String getChannelStatus() {
        return this.f21642h;
    }

    public EncryptionCrypto getEncryption() {
        return this.f21638d;
    }

    public String getPassphrase() {
        return this.f21639e;
    }

    public String getSSID() {
        return this.f21636b;
    }

    public WirelessSecurity getSecurity() {
        return this.f21637c;
    }

    public void setBSSID(String str) {
        this.f21640f = str;
    }

    public void setBand(WirelessBand wirelessBand) {
        this.f21635a = wirelessBand;
    }

    public void setChannel(int i11) {
        this.f21641g = i11;
    }

    public void setChannelStatus(String str) {
        this.f21642h = str;
    }

    public void setEncryption(EncryptionCrypto encryptionCrypto) {
        this.f21638d = encryptionCrypto;
    }

    public void setPassphrase(String str) {
        this.f21639e = str;
    }

    public void setSSID(String str) {
        this.f21636b = str;
    }

    public void setSecurity(WirelessSecurity wirelessSecurity) {
        this.f21637c = wirelessSecurity;
    }
}
