package com.tplink.libtapoiotnetwork.exception;

import androidx.annotation.NonNull;
import java.net.ConnectException;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import n10.a;
import retrofit2.HttpException;

/* JADX INFO: loaded from: classes6.dex */
public class IoTTransportException extends Exception {
    private int errCode;
    private String msg;

    public IoTTransportException(int i11) {
        this.errCode = i11;
        this.msg = a.f83084a.get(Integer.valueOf(i11));
    }

    public static boolean isTransportNotAvailableException(Throwable th2) {
        return (th2 instanceof ProtocolException) || (th2 instanceof UnknownHostException) || (th2 instanceof ConnectException) || (th2 instanceof SocketException) || (th2 instanceof SocketTimeoutException) || ((th2 instanceof HttpException) && ((HttpException) th2).code() >= 300) || ((th2 instanceof IoTTransportException) && !((IoTTransportException) th2).isCancelException());
    }

    public int getErrCode() {
        return this.errCode;
    }

    public String getMsg() {
        return this.msg;
    }

    public boolean isCancelException() {
        return this.errCode == 1001;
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
        return "IoTTransportException{errCode=" + this.errCode + ", msg='" + this.msg + "'}";
    }

    public static boolean isCancelException(Throwable th2) {
        return (th2 instanceof IoTTransportException) && ((IoTTransportException) th2).isCancelException();
    }

    public IoTTransportException(int i11, String str) {
        this.errCode = i11;
        this.msg = str;
    }

    public IoTTransportException(int i11, String str, Exception exc) {
        super(exc);
        this.errCode = i11;
        this.msg = str;
    }
}
