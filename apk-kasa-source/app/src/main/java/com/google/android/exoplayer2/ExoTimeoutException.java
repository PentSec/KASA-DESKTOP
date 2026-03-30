package com.google.android.exoplayer2;

/* JADX INFO: loaded from: classes.dex */
public final class ExoTimeoutException extends RuntimeException {
    public static final int TIMEOUT_OPERATION_DETACH_SURFACE = 3;
    public static final int TIMEOUT_OPERATION_RELEASE = 1;
    public static final int TIMEOUT_OPERATION_SET_FOREGROUND_MODE = 2;
    public static final int TIMEOUT_OPERATION_UNDEFINED = 0;
    public final int timeoutOperation;

    public ExoTimeoutException(int timeoutOperation) {
        super(getErrorMessage(timeoutOperation));
        this.timeoutOperation = timeoutOperation;
    }

    private static String getErrorMessage(int timeoutOperation) {
        return timeoutOperation != 1 ? timeoutOperation != 2 ? timeoutOperation != 3 ? "Undefined timeout." : "Detaching surface timed out." : "Setting foreground mode timed out." : "Player release timed out.";
    }
}
