package com.tplinkra.iot.devices.common;

import java.io.Serializable;

/* JADX INFO: loaded from: classes7.dex */
public class APInfo implements Serializable {
    private static final String TAG = "APInfo";
    private String mBSSID;
    private String mCapabilities;
    private int mChannel;
    private EncryptionCrypto mEncryption;
    private boolean mIsSecured;
    private String mPassphrase;
    private int mRSSI;
    private String mSSID;
    private boolean mSavePassword;
    private WirelessSecurity mSecurity;

    public static APInfo getAPInfo(AccessPoint accessPoint) {
        if (accessPoint == null) {
            return null;
        }
        APInfo aPInfo = new APInfo();
        aPInfo.setSSID(accessPoint.getSsid());
        if (accessPoint.getBssid() != null) {
            aPInfo.setBSSID(accessPoint.getBssid());
        }
        aPInfo.setPassphrase(accessPoint.getPassword());
        if (accessPoint.getKeyType() != null) {
            if (accessPoint.getKeyType() == AccessPointKeyType.WEP) {
                aPInfo.setSecurity(WirelessSecurity.NONE);
                aPInfo.setEncryption(EncryptionCrypto.WEP);
            } else {
                aPInfo.setSecurity(WirelessSecurity.valueOf(accessPoint.getKeyType().getValue().replace('-', '_')));
                if (accessPoint.getCipherType() != null) {
                    aPInfo.setEncryption(EncryptionCrypto.valueOf(accessPoint.getCipherType().getValue()));
                }
            }
        }
        return aPInfo;
    }

    public static AccessPoint getAccessPoint(APInfo aPInfo) {
        if (aPInfo == null) {
            return null;
        }
        AccessPoint accessPoint = new AccessPoint();
        accessPoint.setSsid(aPInfo.getSSID());
        if (aPInfo.getBSSID() != null) {
            accessPoint.setBssid(aPInfo.getBSSID());
        }
        accessPoint.setPassword(aPInfo.getPassphrase());
        if (aPInfo.getEncryption() == EncryptionCrypto.WEP) {
            accessPoint.setKeyType(AccessPointKeyType.WEP);
            accessPoint.setCipherType(AccessPointCipherType.NONE);
        } else {
            accessPoint.setKeyType(AccessPointKeyType.valueOf(aPInfo.getSecurity().toString().replace('_', '-')));
            accessPoint.setCipherType(AccessPointCipherType.valueOf(aPInfo.getEncryption().toString()));
        }
        accessPoint.setSecured(accessPoint.getSecured());
        return accessPoint;
    }

    private WirelessSecurity getWifiSecurity(String str) {
        return (str.contains("WPA2") && str.contains("WPA-")) ? WirelessSecurity.WPA_AUTO : str.contains("WPA2") ? isEnterpriseSecured(str).booleanValue() ? WirelessSecurity.WPA2_ENT : WirelessSecurity.WPA2_PSK : str.contains("WPA-") ? isEnterpriseSecured(str).booleanValue() ? WirelessSecurity.WPA_ENT : WirelessSecurity.WPA_PSK : WirelessSecurity.NONE;
    }

    private Boolean isEnterpriseSecured(String str) {
        return Boolean.valueOf(str.contains("EAP"));
    }

    public String getBSSID() {
        String str = this.mBSSID;
        if (str != null) {
            this.mBSSID = str.toUpperCase();
        }
        return this.mBSSID;
    }

    public String getCapabilities() {
        return this.mCapabilities;
    }

    public int getChannel() {
        return this.mChannel;
    }

    public EncryptionCrypto getEncryption() {
        return this.mEncryption;
    }

    public String getPassphrase() {
        return this.mPassphrase;
    }

    public int getRSSI() {
        return this.mRSSI;
    }

    public String getSSID() {
        return this.mSSID;
    }

    public WirelessSecurity getSecurity() {
        return this.mSecurity;
    }

    public String getSecurityOnboardingString() {
        WirelessSecurity wirelessSecurity = this.mSecurity;
        return wirelessSecurity == WirelessSecurity.WPA_AUTO ? "PSK_AUTO" : wirelessSecurity == WirelessSecurity.WPA2_ENT ? "ENT2" : wirelessSecurity == WirelessSecurity.WPA2_PSK ? "PSK2" : wirelessSecurity == WirelessSecurity.WPA_ENT ? "ENT" : wirelessSecurity == WirelessSecurity.WPA_PSK ? "PSK" : "NONE";
    }

    public boolean isOpen() {
        WirelessSecurity wirelessSecurity = this.mSecurity;
        if (wirelessSecurity != null && wirelessSecurity == WirelessSecurity.NONE && this.mEncryption == EncryptionCrypto.NONE) {
            return true;
        }
        String str = this.mCapabilities;
        return (str == null || str.contains("WPA")) ? false : true;
    }

    public boolean isSecured() {
        return this.mIsSecured;
    }

    public boolean isWEP() {
        EncryptionCrypto encryptionCrypto = this.mEncryption;
        return encryptionCrypto != null && encryptionCrypto == EncryptionCrypto.WEP;
    }

    public boolean isWPA() {
        WirelessSecurity wirelessSecurity = this.mSecurity;
        if (wirelessSecurity != null && wirelessSecurity != WirelessSecurity.NONE) {
            return true;
        }
        String str = this.mCapabilities;
        return str != null && str.contains("WPA");
    }

    public boolean isWireless24() {
        return this.mChannel <= 14;
    }

    public boolean isWireless5() {
        return !isWireless24();
    }

    public boolean savePassword() {
        return this.mSavePassword;
    }

    public void setBSSID(String str) {
        this.mBSSID = str;
    }

    public void setCapabilities(String str) {
        this.mCapabilities = str;
        this.mEncryption = getEncryption(str);
        WirelessSecurity wifiSecurity = getWifiSecurity(this.mCapabilities);
        this.mSecurity = wifiSecurity;
        this.mIsSecured = wifiSecurity != WirelessSecurity.NONE;
    }

    public void setChannel(int i11) {
        this.mChannel = i11;
    }

    public void setEncryption(EncryptionCrypto encryptionCrypto) {
        this.mEncryption = encryptionCrypto;
    }

    public void setIsSecured(boolean z11) {
        this.mIsSecured = z11;
    }

    public void setPassphrase(String str) {
        this.mPassphrase = str;
    }

    public void setRSSI(int i11) {
        this.mRSSI = i11;
    }

    public void setSSID(String str) {
        this.mSSID = str;
    }

    public void setSavePassword(boolean z11) {
        this.mSavePassword = z11;
    }

    public void setSecurity(WirelessSecurity wirelessSecurity) {
        this.mSecurity = wirelessSecurity;
    }

    public String toString() {
        return "APInfo [ssid=" + this.mSSID + ", bssid=" + this.mBSSID + ", security=" + this.mSecurity + ", encryption=" + this.mEncryption + "]";
    }

    private EncryptionCrypto getEncryption(String str) {
        return str.contains("WEP") ? EncryptionCrypto.WEP : (str.contains("CCMP") && str.contains("TKIP")) ? EncryptionCrypto.AUTO : str.contains("CCMP") ? EncryptionCrypto.AES : str.contains("TKIP") ? EncryptionCrypto.TKIP : EncryptionCrypto.NONE;
    }
}
