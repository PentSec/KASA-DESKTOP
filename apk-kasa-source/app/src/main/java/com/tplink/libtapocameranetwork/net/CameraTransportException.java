package com.tplink.libtapocameranetwork.net;

import androidx.annotation.NonNull;
import java.net.ConnectException;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import retrofit2.HttpException;

/* JADX INFO: loaded from: classes6.dex */
public class CameraTransportException extends Exception {
    public static final int ERR_CODE_NO_AVAILABLE_TRANSPORT = -2;
    public static final int ERR_CODE_NULL_TRANSPORT = -1;
    private int errCode;
    private String msg;

    public CameraTransportException(int i11) {
        this.errCode = i11;
        this.msg = "";
    }

    public static boolean isTransportNotAvailableException(Throwable th2) {
        return (th2 instanceof ProtocolException) || (th2 instanceof UnknownHostException) || (th2 instanceof ConnectException) || (th2 instanceof SocketException) || (th2 instanceof SocketTimeoutException) || ((th2 instanceof HttpException) && ((HttpException) th2).code() >= 300) || (th2 instanceof CameraTransportException);
    }

    public int getErrCode() {
        return this.errCode;
    }

    public String getMsg() {
        return this.msg;
    }

    public void setErrCode(int i11) {
        this.errCode = i11;
    }

    public void setMsg(String str) {
        this.msg = str;
    }

    @Override // java.lang.Throwable
    @NonNull
    public String toString() {
        return "CameraTransportException{errCode=" + this.errCode + ", msg='" + this.msg + "'}";
    }

    public CameraTransportException(int i11, String str) {
        this.errCode = i11;
        this.msg = str;
    }
}
