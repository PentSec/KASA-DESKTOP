package com.tplink.libtapoiotnetwork.transport.http.bean.login;

import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class LoginDeviceResponse {

    @c("error_code")
    private int errorCode;
    private ResultBean result;

    public static class ResultBean {
        private String token;

        public String getToken() {
            return this.token;
        }

        public void setToken(String str) {
            this.token = str;
        }
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public ResultBean getResult() {
        return this.result;
    }

    public void setErrorCode(int i11) {
        this.errorCode = i11;
    }

    public void setResult(ResultBean resultBean) {
        this.result = resultBean;
    }
}
