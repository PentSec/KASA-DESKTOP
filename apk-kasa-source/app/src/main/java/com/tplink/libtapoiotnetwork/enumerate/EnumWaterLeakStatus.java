package com.tplink.libtapoiotnetwork.enumerate;

import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: EnumWaterLeakStatus.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/tplink/libtapoiotnetwork/enumerate/EnumWaterLeakStatus;", "", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Companion", "a", "WATER_LEAK", "WATER_DRY", "NORMAL", "libtapoiotnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public enum EnumWaterLeakStatus {
    WATER_LEAK("water_leak"),
    WATER_DRY("water_dry"),
    NORMAL("normal");


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String value;

    /* JADX INFO: renamed from: com.tplink.libtapoiotnetwork.enumerate.EnumWaterLeakStatus$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: EnumWaterLeakStatus.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007¨\u0006\b"}, d2 = {"Lcom/tplink/libtapoiotnetwork/enumerate/EnumWaterLeakStatus$a;", "", "", DefaultStatesBean.KEY_STATE, "Lcom/tplink/libtapoiotnetwork/enumerate/EnumWaterLeakStatus;", "a", "<init>", "()V", "libtapoiotnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final EnumWaterLeakStatus a(String state) {
            if (state == null) {
                return null;
            }
            for (EnumWaterLeakStatus enumWaterLeakStatus : EnumWaterLeakStatus.values()) {
                if (j.c(enumWaterLeakStatus.getValue(), state)) {
                    return enumWaterLeakStatus;
                }
            }
            return null;
        }

        private Companion() {
        }
    }

    EnumWaterLeakStatus(String str) {
        this.value = str;
    }

    public static final EnumWaterLeakStatus fromString(String str) {
        return INSTANCE.a(str);
    }

    public final String getValue() {
        return this.value;
    }
}
