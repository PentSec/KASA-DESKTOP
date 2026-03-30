package com.tplink.libtapoiotnetwork.enumerate;

import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: EnumOverheatStatus.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/tplink/libtapoiotnetwork/enumerate/EnumOverheatStatus;", "", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Companion", "a", "OVERHEATED", "COOL_DOWN", "NORMAL", "libtapoiotnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public enum EnumOverheatStatus {
    OVERHEATED(STR_OVERHEATED),
    COOL_DOWN(STR_COOL_DOWN),
    NORMAL("normal");


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String STR_COOL_DOWN = "cool_down";
    public static final String STR_NORMAL = "normal";
    public static final String STR_OVERHEATED = "overheated";
    private final String value;

    /* JADX INFO: renamed from: com.tplink.libtapoiotnetwork.enumerate.EnumOverheatStatus$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: EnumOverheatStatus.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007R\u0014\u0010\u0006\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0007R\u0014\u0010\t\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/tplink/libtapoiotnetwork/enumerate/EnumOverheatStatus$a;", "", "", DefaultStatesBean.KEY_STATE, "Lcom/tplink/libtapoiotnetwork/enumerate/EnumOverheatStatus;", "a", "STR_COOL_DOWN", "Ljava/lang/String;", "STR_NORMAL", "STR_OVERHEATED", "<init>", "()V", "libtapoiotnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final EnumOverheatStatus a(String state) {
            if (state == null) {
                return null;
            }
            for (EnumOverheatStatus enumOverheatStatus : EnumOverheatStatus.values()) {
                if (j.c(enumOverheatStatus.getValue(), state)) {
                    return enumOverheatStatus;
                }
            }
            return null;
        }

        private Companion() {
        }
    }

    EnumOverheatStatus(String str) {
        this.value = str;
    }

    public static final EnumOverheatStatus fromString(String str) {
        return INSTANCE.a(str);
    }

    public final String getValue() {
        return this.value;
    }
}
