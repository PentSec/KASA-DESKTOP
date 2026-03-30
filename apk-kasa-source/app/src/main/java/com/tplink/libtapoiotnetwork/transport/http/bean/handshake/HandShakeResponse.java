package com.tplink.libtapoiotnetwork.transport.http.bean.handshake;

import androidx.annotation.Keep;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public class HandShakeResponse {
    private String errMsg;

    @c("error_code")
    private int errorCode;
    private ResultBean result;

    public static class ResultBean {
        private String key;

        public String getKey() {
            return this.key;
        }

        public void setKey(String str) {
            this.key = str;
        }
    }

    public String getErrMsg() {
        return this.errMsg;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public ResultBean getResult() {
        return this.result;
    }

    public void setErrMsg(String str) {
        this.errMsg = str;
    }

    public void setErrorCode(int i11) {
        this.errorCode = i11;
    }

    public void setResult(ResultBean resultBean) {
        this.result = resultBean;
    }
}
