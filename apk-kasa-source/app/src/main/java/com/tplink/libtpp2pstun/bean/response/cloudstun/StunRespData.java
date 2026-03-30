package com.tplink.libtpp2pstun.bean.response.cloudstun;

import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class StunRespData {

    @c("error_code")
    private int errorCode;

    @c("err_msg")
    private String errorMessage;

    @c("smartlife.cam.ipcamera.p2p")
    private StunRespBeanWrapper kasa;

    @c("result")
    private StunRespBean result;

    public int getErrorCode() {
        return this.errorCode;
    }

    public String getErrorMessage() {
        return this.errorMessage;
    }

    public StunRespBeanWrapper getKasa() {
        return this.kasa;
    }

    public StunRespBean getResult() {
        return this.result;
    }

    public void setErrorCode(int errorCode) {
        this.errorCode = errorCode;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    public void setKasa(StunRespBeanWrapper kasa) {
        this.kasa = kasa;
    }

    public void setResult(StunRespBean result) {
        this.result = result;
    }
}
