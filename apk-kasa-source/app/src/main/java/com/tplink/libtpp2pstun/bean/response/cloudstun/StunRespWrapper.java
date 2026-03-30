package com.tplink.libtpp2pstun.bean.response.cloudstun;

import androidx.core.app.NotificationCompat;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class StunRespWrapper {

    @c("error_code")
    private int errorCode;

    @c(NotificationCompat.CATEGORY_MESSAGE)
    private String msg;

    @c("outputParams")
    private StunRespWrapperContent outputParams;

    @c("result")
    private StunRespWrapperContent result;

    public int getErrorCode() {
        return this.errorCode;
    }

    public String getMsg() {
        return this.msg;
    }

    public StunRespWrapperContent getOutputParams() {
        return this.outputParams;
    }

    public StunRespWrapperContent getResult() {
        return this.result;
    }

    public boolean isMsgNull() {
        return this.msg == null;
    }

    public void setErrorCode(int errorCode) {
        this.errorCode = errorCode;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public void setOutputParams(StunRespWrapperContent outputParams) {
        this.outputParams = outputParams;
    }

    public void setResult(StunRespWrapperContent result) {
        this.result = result;
    }
}
