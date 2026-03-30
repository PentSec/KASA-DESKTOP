package com.tplink.libtpp2prelay.bean.response.cloudrelay;

import androidx.core.app.NotificationCompat;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class RelayResponseWrapper {

    @c("error_code")
    private int errorCode;

    @c(NotificationCompat.CATEGORY_MESSAGE)
    private String msg;

    @c("outputParams")
    private RelayResponseContent outputParams;

    @c("result")
    private RelayResponseContent result;

    public int getErrorCode() {
        return this.errorCode;
    }

    public String getMsg() {
        return this.msg;
    }

    public RelayResponseContent getOutputParams() {
        return this.outputParams;
    }

    public RelayResponseContent getResult() {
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

    public void setOutputParams(RelayResponseContent outputParams) {
        this.outputParams = outputParams;
    }

    public void setResult(RelayResponseContent result) {
        this.result = result;
    }
}
