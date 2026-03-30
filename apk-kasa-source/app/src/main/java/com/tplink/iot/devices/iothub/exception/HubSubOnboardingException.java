package com.tplink.iot.devices.iothub.exception;

import kotlin.Metadata;

/* JADX INFO: compiled from: HubSubOnboardingException.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0016\u0018\u0000 \n2\u00060\u0001j\u0002`\u0002:\u0001\u000bB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/tplink/iot/devices/iothub/exception/HubSubOnboardingException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "", "errorCode", "I", "getErrorCode", "()I", "<init>", "(I)V", "Companion", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public class HubSubOnboardingException extends Exception {
    public static final int ERR_CODE_NEED_UPGRADE = -1;
    public static final int ERR_CODE_REACH_MAX_LOAD = -2;
    private final int errorCode;

    public HubSubOnboardingException(int i11) {
        this.errorCode = i11;
    }

    public final int getErrorCode() {
        return this.errorCode;
    }
}
