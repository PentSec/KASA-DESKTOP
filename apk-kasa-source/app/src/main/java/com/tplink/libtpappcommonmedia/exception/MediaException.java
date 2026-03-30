package com.tplink.libtpappcommonmedia.exception;

/* JADX INFO: loaded from: classes6.dex */
public class MediaException extends Exception {
    public static final int AUDIO_PARAMS_INVALID = -52423;
    public static final int CONNECTION_ERROR = -10001;
    public static final int DEVICE_NAME_EXCESSIVE = -63103;
    public static final int INVALID_DATA = -10002;
    public static final int METHOD_DO_NOT_EXIST = -40210;
    public static final int MOTOR_BUSY = -64303;
    public static final int MOTOR_LOCKED_ROTOR = -64304;
    public static final int PRESET_ADD_MOVING = -64305;
    public static final int PRESET_SATURATED = -64306;
    public static final int SD_CARD_UNPLUGGED = -52409;
    public static final int TALK_IS_USED = -52411;
    public static final int TALK_WAY_WAS_USED = -52411;
    public static final int TOO_MANY_CLIENT = -52407;
    public static final int TOO_MANY_HTTPS_CLIENT = -52419;
    public static final int TOO_MANY_REQUEST = -52405;
    public static final int TOO_MANY_USR_ITEM = -52409;
    public static final int USER_ID_EMPLOYED = -71102;
    public static final int USER_ID_FULL = -71101;
    public static final int USER_ID_INVALID = -71103;
    public static final int VOD_INVALID_REQUEST = -52402;
    public static final int VOD_SESSION_FULL = -52435;
    public static final int VOD_SESSION_OCCUPIED = -52417;
    private final int errorCode;
    private final String message;
    private final String method;

    public MediaException(int errorCode, String message) {
        this.errorCode = errorCode;
        this.method = null;
        this.message = message;
    }

    public static boolean isSpecifiedError(int error) {
        return error == -52411 || error == -52405 || error == -52407 || error == -52409 || error == -52423 || error == -52435 || error == -52417;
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

    @Override // java.lang.Throwable
    public String toString() {
        return "MediaException{errorCode=" + this.errorCode + ", method='" + this.method + "', message='" + this.message + "'}";
    }

    public MediaException(int errorCode, String method, String message) {
        this.errorCode = errorCode;
        this.method = method;
        this.message = message;
    }
}
