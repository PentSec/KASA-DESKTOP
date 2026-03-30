package com.tplink.libcloud.exception;

import androidx.core.app.NotificationCompat;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.HitTask;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class NbuCloudException extends Exception {
    public static final int NBU_CLOUD_DATA_PARTITION_ISOLATION_REFRESH = 20000;

    @c(alternate = {"code"}, value = "errorCode")
    private int errorCode;

    @c(alternate = {HitTask.PushType.MESSAGE}, value = NotificationCompat.CATEGORY_MESSAGE)
    private String msg;
    public String serverUrl;

    public NbuCloudException(String str) {
        this.msg = str;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public String getMsg() {
        return this.msg;
    }

    public String getServerUrl() {
        return this.serverUrl;
    }

    public void setErrorCode(int i11) {
        this.errorCode = i11;
    }

    public void setMsg(String str) {
        this.msg = str;
    }

    public void setServerUrl(String str) {
        this.serverUrl = str;
    }

    public NbuCloudException(int i11, String str) {
        this.errorCode = i11;
        this.msg = str;
    }
}
