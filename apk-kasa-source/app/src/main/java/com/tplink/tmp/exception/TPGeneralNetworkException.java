package com.tplink.tmp.exception;

import je0.c;
import org.json.JSONException;
import org.json.b;

/* JADX INFO: loaded from: classes4.dex */
public class TPGeneralNetworkException extends Exception {
    private int errCode;
    private String errMsg;

    public TPGeneralNetworkException(int i11) {
        this.errCode = i11;
        this.errMsg = c.f79985g.get(Integer.valueOf(i11));
    }

    public static boolean isCancelException(Throwable th2) {
        return (th2 instanceof TPGeneralNetworkException) && -1010 == ((TPGeneralNetworkException) th2).getErrCode();
    }

    public static boolean isClientException(Throwable th2) {
        return (th2 instanceof TPGeneralNetworkException) && -1008 == ((TPGeneralNetworkException) th2).getErrCode();
    }

    public int getErrCode() {
        return this.errCode;
    }

    public String getErrMsg() {
        return this.errMsg;
    }

    public void setErrCode(int i11) {
        this.errCode = i11;
    }

    public void setErrMsg(String str) {
        this.errMsg = str;
    }

    @Override // java.lang.Throwable
    public String toString() {
        b bVar = new b();
        try {
            bVar.put("errCode", this.errCode);
            bVar.put("errMsg", this.errMsg);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        return bVar.toString();
    }

    public TPGeneralNetworkException(int i11, String str) {
        this.errCode = i11;
        this.errMsg = str;
    }
}
