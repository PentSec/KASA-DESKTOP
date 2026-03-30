package com.tplink.libtpp2pstun.bean.request.cloudp2pconnect;

import com.tplinkra.db.android.model.lightingeffects.LocalDBAbstractLightingEffect;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class StunRequestBean {

    @c("app_imp_version")
    private int appImpVersion;

    @c("local_server_port")
    private Integer localServerPort;

    @c("nat_type")
    private int natType;

    @c("pri_ip")
    private String privateIp;

    @c("pri_port")
    private int privatePort;

    @c("pub_ip")
    private String publicIp;

    @c("pub_port")
    private int publicPort;

    @c("share_info")
    private String shareInfo;

    @c("stun_url")
    private String stunUrl;

    @c(LocalDBAbstractLightingEffect.VERSION)
    private String version;

    public int getAppImpVersion() {
        return this.appImpVersion;
    }

    public Integer getLocalServerPort() {
        return this.localServerPort;
    }

    public int getNatType() {
        return this.natType;
    }

    public String getPrivateIp() {
        return this.privateIp;
    }

    public int getPrivatePort() {
        return this.privatePort;
    }

    public String getPublicIp() {
        return this.publicIp;
    }

    public int getPublicPort() {
        return this.publicPort;
    }

    public String getShareInfo() {
        return this.shareInfo;
    }

    public String getStunUrl() {
        return this.stunUrl;
    }

    public String getVersion() {
        return this.version;
    }

    public void setAppImpVersion(int appImpVersion) {
        this.appImpVersion = appImpVersion;
    }

    public void setLocalServerPort(Integer localServerPort) {
        this.localServerPort = localServerPort;
    }

    public void setNatType(int natType) {
        this.natType = natType;
    }

    public void setPrivateIp(String privateIp) {
        this.privateIp = privateIp;
    }

    public void setPrivatePort(int privatePort) {
        this.privatePort = privatePort;
    }

    public void setPublicIp(String publicIp) {
        this.publicIp = publicIp;
    }

    public void setPublicPort(int publicPort) {
        this.publicPort = publicPort;
    }

    public void setShareInfo(String shareInfo) {
        this.shareInfo = shareInfo;
    }

    public void setStunUrl(String stunUrl) {
        this.stunUrl = stunUrl;
    }

    public void setVersion(String version) {
        this.version = version;
    }
}
