package com.tplink.libtpnetwork.IoTNetwork.bean.common.result;

import java.io.Serializable;

/* JADX INFO: loaded from: classes6.dex */
public class CloudConnectStatus implements Serializable {
    public static final int ERROR_CODE_CLOUD_SEND_CONNECT_FAIL = 1;
    public static final String ERROR_MSG_CLOUD_SEND_CONNECT_FAIL = "send_connect_fail";
    private int errorCode;
    private String errorMsg;

    public CloudConnectStatus(int i11, String str) {
        this.errorCode = i11;
        this.errorMsg = str;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public String getErrorMsg() {
        return this.errorMsg;
    }

    public void setErrorCode(int i11) {
        this.errorCode = i11;
    }

    public void setErrorMsg(String str) {
        this.errorMsg = str;
    }
}
