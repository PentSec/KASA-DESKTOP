package com.tplinkra.rangeextender.re350k.xml;

import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = "http://iot.tpri.tp-link.com/")
@Root(name = "DownlinkInfo")
public class DownlinkInfo {

    @Element(name = "band", required = false)
    private String band;

    @Element(name = "bssid", required = false)
    private String bssid;

    @Element(name = "channel", required = false)
    private Integer channel;

    @Element(name = "channel_status", required = false)
    private String channelStatus;

    @Element(name = "connected", required = false)
    private Boolean connected;

    @Element(name = "encryption", required = false)
    private String encryption;

    @Element(name = "mac_address", required = false)
    private String macAddress;

    @Element(name = "passphrase", required = false)
    private String passphrase;

    @Element(name = "radius_info", required = false)
    private RadiusInfo radiusInfo;

    @Element(name = "rssi", required = false)
    private Integer rssi;

    @Element(name = "ssid", required = false)
    private String ssid;

    @Element(name = "wpa_mode", required = false)
    private String wpaMode;

    public String getBand() {
        return this.band;
    }

    public String getBssid() {
        return this.bssid;
    }

    public Integer getChannel() {
        return this.channel;
    }

    public String getChannelStatus() {
        return this.channelStatus;
    }

    public Boolean getConnected() {
        return this.connected;
    }

    public String getEncryption() {
        return this.encryption;
    }

    public String getMacAddress() {
        return this.macAddress;
    }

    public String getPassphrase() {
        return this.passphrase;
    }

    public RadiusInfo getRadiusInfo() {
        return this.radiusInfo;
    }

    public Integer getRssi() {
        return this.rssi;
    }

    public String getSsid() {
        return this.ssid;
    }

    public String getWpaMode() {
        return this.wpaMode;
    }

    public void setBand(String str) {
        this.band = str;
    }

    public void setBssid(String str) {
        this.bssid = str;
    }

    public void setChannel(Integer num) {
        this.channel = num;
    }

    public void setChannelStatus(String str) {
        this.channelStatus = str;
    }

    public void setConnected(Boolean bool) {
        this.connected = bool;
    }

    public void setEncryption(String str) {
        this.encryption = str;
    }

    public void setMacAddress(String str) {
        this.macAddress = str;
    }

    public void setPassphrase(String str) {
        this.passphrase = str;
    }

    public void setRadiusInfo(RadiusInfo radiusInfo) {
        this.radiusInfo = radiusInfo;
    }

    public void setRssi(Integer num) {
        this.rssi = num;
    }

    public void setSsid(String str) {
        this.ssid = str;
    }

    public void setWpaMode(String str) {
        this.wpaMode = str;
    }
}
