package com.tplink.libtpp2pstun.bean.response.cloudstun;

import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class StunRespBean {

    @c("is_ready")
    private int isReady;

    @c("local_server_port")
    private Integer localServerPort;

    @c("nat_type")
    private Integer natType;

    @c("pri_ip")
    private String privateIp;

    @c("pri_port")
    private int privatePort;

    @c("pub_ip")
    private String publicIp;

    @c("pub_port")
    private int publicPort;

    @c("sid")
    private String sid;

    public int getIsReady() {
        return this.isReady;
    }

    public Integer getLocalServerPort() {
        return this.localServerPort;
    }

    public Integer getNatType() {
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

    public String getSid() {
        return this.sid;
    }

    public void setIsReady(int isReady) {
        this.isReady = isReady;
    }

    public void setLocalServerPort(Integer localServerPort) {
        this.localServerPort = localServerPort;
    }

    public void setNatType(Integer natType) {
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

    public void setSid(String sid) {
        this.sid = sid;
    }
}
