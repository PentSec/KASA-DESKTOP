package com.tplink.hellotp.model;

import com.tplinkra.iot.devices.common.EncryptionCrypto;
import com.tplinkra.iot.devices.common.WirelessSecurity;

/* JADX INFO: loaded from: classes3.dex */
public class UplinkInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WirelessBand f21762a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f21763b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f21764c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private WirelessSecurity f21765d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private EncryptionCrypto f21766e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f21767f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f21768g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f21769h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f21770i = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f21771j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f21772k = Integer.MIN_VALUE;

    public String getBSSID() {
        return this.f21769h;
    }

    public WirelessBand getBand() {
        return this.f21762a;
    }

    public int getChannel() {
        return this.f21770i;
    }

    public String getChannelStatus() {
        return this.f21771j;
    }

    public EncryptionCrypto getEncryption() {
        return this.f21766e;
    }

    public String getMacAddress() {
        return this.f21768g;
    }

    public String getPassphrase() {
        return this.f21767f;
    }

    public int getRssi() {
        return this.f21772k;
    }

    public String getSSID() {
        return this.f21763b;
    }

    public WirelessSecurity getSecurity() {
        return this.f21765d;
    }

    public void setBSSID(String str) {
        this.f21769h = str;
    }

    public void setBand(WirelessBand wirelessBand) {
        this.f21762a = wirelessBand;
    }

    public void setChannel(int i11) {
        this.f21770i = i11;
    }

    public void setChannelStatus(String str) {
        this.f21771j = str;
    }

    public void setConnected(boolean z11) {
        this.f21764c = z11;
    }

    public void setEncryption(EncryptionCrypto encryptionCrypto) {
        this.f21766e = encryptionCrypto;
    }

    public void setMacAddress(String str) {
        this.f21768g = str;
    }

    public void setPassphrase(String str) {
        this.f21767f = str;
    }

    public void setRssi(int i11) {
        this.f21772k = i11;
    }

    public void setSSID(String str) {
        this.f21763b = str;
    }

    public void setSecurity(WirelessSecurity wirelessSecurity) {
        this.f21765d = wirelessSecurity;
    }
}
