package com.tplink.libtpnetwork.robotnetwork.exception;

/* JADX INFO: loaded from: classes6.dex */
public class RobotException extends Exception {
    private final int errorCode;
    private final String message;
    private final String method;

    public RobotException(int i11, String str) {
        this.errorCode = i11;
        this.method = null;
        this.message = str;
    }

    public static boolean isLocalLoginFail(Throwable th2) {
        return (th2 instanceof RobotException) && ((RobotException) th2).getErrorCode() == -1501;
    }

    public static boolean isRobotClientTransportNull(Throwable th2) {
        return (th2 instanceof RobotException) && ((RobotException) th2).getErrorCode() == -2;
    }

    public static boolean isSpecifiedTransportNull(Throwable th2) {
        return (th2 instanceof RobotException) && ((RobotException) th2).getErrorCode() == -3;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.message;
    }

    public String getMethod() {
        return this.method;
    }

    public RobotException(int i11, String str, String str2) {
        this.errorCode = i11;
        this.method = str;
        this.message = str2;
    }
}
