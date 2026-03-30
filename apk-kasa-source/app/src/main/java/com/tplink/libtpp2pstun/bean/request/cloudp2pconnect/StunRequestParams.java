package com.tplink.libtpp2pstun.bean.request.cloudp2pconnect;

import com.google.firebase.analytics.FirebaseAnalytics;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class StunRequestParams {

    @c("params")
    private StunRequestBeanWrapper c420Params;

    @c("smartlife.cam.ipcamera.p2p")
    private StunRequestBeanWrapper kasa;

    @c(FirebaseAnalytics.Param.METHOD)
    private String method;

    @c("p2p")
    private StunRequestBeanWrapper params;

    public StunRequestBeanWrapper getC420Params() {
        return this.c420Params;
    }

    public StunRequestBeanWrapper getKasa() {
        return this.kasa;
    }

    public String getMethod() {
        return this.method;
    }

    public StunRequestBeanWrapper getParams() {
        return this.params;
    }

    public void setC420Params(StunRequestBeanWrapper c420Params) {
        this.c420Params = c420Params;
    }

    public void setKasa(StunRequestBeanWrapper kasa) {
        this.kasa = kasa;
    }

    public void setMethod(String method) {
        this.method = method;
    }

    public void setParams(StunRequestBeanWrapper params) {
        this.params = params;
    }
}
