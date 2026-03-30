package com.tplink.libtpp2pstun.bean.request.cloudstunisready;

import com.google.firebase.analytics.FirebaseAnalytics;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class CheckStunParams {

    @c("params")
    private CheckStunBeanWrapper c420Param;

    @c("smartlife.cam.ipcamera.p2p")
    private CheckStunBeanWrapper kasa;

    @c(FirebaseAnalytics.Param.METHOD)
    private String method;

    @c("p2p")
    private CheckStunBeanWrapper param;

    public CheckStunBeanWrapper getC420Param() {
        return this.c420Param;
    }

    public CheckStunBeanWrapper getKasa() {
        return this.kasa;
    }

    public String getMethod() {
        return this.method;
    }

    public CheckStunBeanWrapper getParam() {
        return this.param;
    }

    public void setC420Param(CheckStunBeanWrapper c420Params) {
        this.c420Param = c420Params;
    }

    public void setKasa(CheckStunBeanWrapper kasa) {
        this.kasa = kasa;
    }

    public void setMethod(String method) {
        this.method = method;
    }

    public void setParam(CheckStunBeanWrapper param) {
        this.param = param;
    }
}
