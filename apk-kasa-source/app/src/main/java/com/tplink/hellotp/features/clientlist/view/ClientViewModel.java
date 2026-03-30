package com.tplink.hellotp.features.clientlist.view;

import com.tplinkra.iot.devices.common.NetworkType;
import com.tplinkra.iot.devices.rangeextender.impl.Client;
import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public class ClientViewModel implements Serializable {
    private static final long serialVersionUID = -8581237737971660497L;
    private boolean aclEnabled;
    private Integer connTime;
    private String hostname;
    private boolean inBlackListMode;
    private boolean inWhiteList;
    private String ipAddress;
    private Integer linkSpeed;
    private String macAddress;
    private NetworkType networkType;

    public static ClientViewModel fromClient(Client client) {
        ClientViewModel clientViewModel = new ClientViewModel();
        clientViewModel.setConnTime(client.getConnTime());
        clientViewModel.setHostname(client.getHostname());
        clientViewModel.setIpAddress(client.getIpAddress());
        clientViewModel.setLinkSpeed(client.getLinkSpeed());
        clientViewModel.setMacAddress(client.getMacAddress());
        clientViewModel.setNetworkType(client.getNetworkType());
        return clientViewModel;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        return obj instanceof ClientViewModel ? this.macAddress.toUpperCase().equals(((ClientViewModel) obj).getMacAddress().toUpperCase()) : super.equals(obj);
    }

    public Integer getConnTime() {
        return this.connTime;
    }

    public String getHostname() {
        return this.hostname;
    }

    public String getIpAddress() {
        return this.ipAddress;
    }

    public Integer getLinkSpeed() {
        return this.linkSpeed;
    }

    public String getMacAddress() {
        return this.macAddress;
    }

    public NetworkType getNetworkType() {
        return this.networkType;
    }

    public int hashCode() {
        String str = this.macAddress;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public boolean isAclEnabled() {
        return this.aclEnabled;
    }

    public boolean isInBlackListMode() {
        return this.inBlackListMode;
    }

    public boolean isInWhiteList() {
        return this.inWhiteList;
    }

    public void setAclEnabled(boolean z11) {
        this.aclEnabled = z11;
    }

    public void setConnTime(Integer num) {
        this.connTime = num;
    }

    public void setHostname(String str) {
        this.hostname = str;
    }

    public void setInBlackListMode(boolean z11) {
        this.inBlackListMode = z11;
    }

    public void setInWhiteList(boolean z11) {
        this.inWhiteList = z11;
    }

    public void setIpAddress(String str) {
        this.ipAddress = str;
    }

    public void setLinkSpeed(Integer num) {
        this.linkSpeed = num;
    }

    public void setMacAddress(String str) {
        this.macAddress = str;
    }

    public void setNetworkType(NetworkType networkType) {
        this.networkType = networkType;
    }
}
