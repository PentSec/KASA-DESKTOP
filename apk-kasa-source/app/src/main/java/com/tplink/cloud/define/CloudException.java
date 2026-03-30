package com.tplink.cloud.define;

import com.tplinkra.iot.ErrorConstants;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import retrofit2.HttpException;

/* JADX INFO: loaded from: classes3.dex */
public class CloudException extends Exception {
    private int errCode;
    private String msg;

    public CloudException() {
    }

    public static boolean isCloudAuthException(int i11) {
        if (i11 == -23029 || i11 == -23003 || i11 == -20684 || i11 == -20681 || i11 == -20661 || i11 == -20651 || i11 == -20615 || i11 == -20607 || i11 == -20004 || i11 == -10306) {
            return true;
        }
        switch (i11) {
            case ErrorConstants.ACCOUNT_MFA_ENABLED /* -20677 */:
            case -20676:
            case ErrorConstants.APP_ACCOUNT_LOGGED_IN_OTHER_PLACES /* -20675 */:
                return true;
            default:
                switch (i11) {
                    case ErrorConstants.APP_ACCOUNT_INACTIVE /* -20602 */:
                    case ErrorConstants.APP_CREDENTIAL_MISMATCH /* -20601 */:
                    case -20600:
                        return true;
                    default:
                        switch (i11) {
                            case ErrorConstants.APP_INVAID_USERNAME /* -20202 */:
                            case ErrorConstants.APP_INVALID_PHONE /* -20201 */:
                            case ErrorConstants.APP_INVALID_EMAIL /* -20200 */:
                                return true;
                            default:
                                return false;
                        }
                }
        }
    }

    public static boolean isCloudStatusException(Throwable th2) {
        return (th2 instanceof ProtocolException) || (th2 instanceof UnknownHostException) || (th2 instanceof SocketException) || (th2 instanceof SocketTimeoutException) || (th2 instanceof HttpException);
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

    public CloudException(int i11, String str) {
        super(str);
        this.errCode = i11;
        this.msg = str;
    }

    public static boolean isCloudAuthException(Throwable th2) {
        if (th2 instanceof CloudException) {
            return isCloudAuthException(((CloudException) th2).getErrCode());
        }
        return false;
    }
}
