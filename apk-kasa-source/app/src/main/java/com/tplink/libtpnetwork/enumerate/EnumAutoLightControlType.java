package com.tplink.libtpnetwork.enumerate;

import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: EnumAutoLightControlType.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/tplink/libtpnetwork/enumerate/EnumAutoLightControlType;", "", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Companion", "a", "CUSTOM", "PRESET", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public enum EnumAutoLightControlType {
    CUSTOM("custom"),
    PRESET(TYPE_PRESET);


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String TYPE_CUSTOM = "custom";
    public static final String TYPE_PRESET = "preset";
    private final String value;

    /* JADX INFO: renamed from: com.tplink.libtpnetwork.enumerate.EnumAutoLightControlType$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: EnumAutoLightControlType.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007R\u0014\u0010\u0006\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/tplink/libtpnetwork/enumerate/EnumAutoLightControlType$a;", "", "", "type", "Lcom/tplink/libtpnetwork/enumerate/EnumAutoLightControlType;", "a", "TYPE_CUSTOM", "Ljava/lang/String;", "TYPE_PRESET", "<init>", "()V", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final EnumAutoLightControlType a(String type) {
            if (type == null) {
                return null;
            }
            for (EnumAutoLightControlType enumAutoLightControlType : EnumAutoLightControlType.values()) {
                if (j.c(enumAutoLightControlType.getValue(), type)) {
                    return enumAutoLightControlType;
                }
            }
            return null;
        }

        private Companion() {
        }
    }

    EnumAutoLightControlType(String str) {
        this.value = str;
    }

    public static final EnumAutoLightControlType fromString(String str) {
        return INSTANCE.a(str);
    }

    public final String getValue() {
        return this.value;
    }
}
