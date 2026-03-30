package com.tplink.libtapoiotnetwork.enumerate;

import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: EnumTRVState.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0015"}, d2 = {"Lcom/tplink/libtapoiotnetwork/enumerate/EnumTRVState;", "", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Companion", "a", "HEATING", "FROST_PROTECTION", "PROGRESS_CALIBRATION", "REMOVING_SCALE", "SHUTDOWN", "DEVICE_ERROR", "WINDOW_OPEN", "LOW_BATTERY", "BOOST", "HOLD_ON", "libtapoiotnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public enum EnumTRVState {
    HEATING(TRV_HEATING),
    FROST_PROTECTION(TRV_FROST_PROTECTION),
    PROGRESS_CALIBRATION(TRV_PROGRESS_CALIBRATION),
    REMOVING_SCALE(TRV_REMOVING_SCALE),
    SHUTDOWN(TRV_SHUTDOWN),
    DEVICE_ERROR(TRV_DEVICE_ERROR),
    WINDOW_OPEN(TRV_WINDOW_OPEN),
    LOW_BATTERY(TRV_LOW_BATTERY),
    BOOST(TRV_BOOST),
    HOLD_ON(TRV_HOLD_ON);


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String TRV_BOOST = "boost";
    public static final String TRV_DEVICE_ERROR = "device_error";
    public static final String TRV_FROST_PROTECTION = "frost_protection";
    public static final String TRV_HEATING = "heating";
    public static final String TRV_HOLD_ON = "hold_on";
    public static final String TRV_LOW_BATTERY = "low_battery";
    public static final String TRV_PROGRESS_CALIBRATION = "progress_calibration";
    public static final String TRV_REMOVING_SCALE = "removing_scale";
    public static final String TRV_SHUTDOWN = "shutdown";
    public static final String TRV_UNKNOWN = "unknown";
    public static final String TRV_WINDOW_OPEN = "window_open";
    private final String value;

    /* JADX INFO: renamed from: com.tplink.libtapoiotnetwork.enumerate.EnumTRVState$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: EnumTRVState.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007R\u0014\u0010\u0006\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0007R\u0014\u0010\t\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u0014\u0010\f\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u0007R\u0014\u0010\r\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u0014\u0010\u000e\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0007R\u0014\u0010\u000f\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u0014\u0010\u0010\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0007R\u0014\u0010\u0011\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/tplink/libtapoiotnetwork/enumerate/EnumTRVState$a;", "", "", DefaultStatesBean.KEY_STATE, "Lcom/tplink/libtapoiotnetwork/enumerate/EnumTRVState;", "a", "TRV_BOOST", "Ljava/lang/String;", "TRV_DEVICE_ERROR", "TRV_FROST_PROTECTION", "TRV_HEATING", "TRV_HOLD_ON", "TRV_LOW_BATTERY", "TRV_PROGRESS_CALIBRATION", "TRV_REMOVING_SCALE", "TRV_SHUTDOWN", "TRV_UNKNOWN", "TRV_WINDOW_OPEN", "<init>", "()V", "libtapoiotnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final EnumTRVState a(String state) {
            if (state == null) {
                return null;
            }
            for (EnumTRVState enumTRVState : EnumTRVState.values()) {
                if (j.c(enumTRVState.getValue(), state)) {
                    return enumTRVState;
                }
            }
            return null;
        }

        private Companion() {
        }
    }

    EnumTRVState(String str) {
        this.value = str;
    }

    public static final EnumTRVState fromString(String str) {
        return INSTANCE.a(str);
    }

    public final String getValue() {
        return this.value;
    }
}
