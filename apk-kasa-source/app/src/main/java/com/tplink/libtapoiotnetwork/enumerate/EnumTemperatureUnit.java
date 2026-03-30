package com.tplink.libtapoiotnetwork.enumerate;

import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: EnumTemperatureUnit.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0001\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0003\u001a\u00020\u0002H&R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/tplink/libtapoiotnetwork/enumerate/EnumTemperatureUnit;", "", "", "getUnitText", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Companion", "a", "CELSIUS", "FAHRENHEIT", "libtapoiotnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public enum EnumTemperatureUnit {
    CELSIUS { // from class: com.tplink.libtapoiotnetwork.enumerate.EnumTemperatureUnit.CELSIUS
        @Override // com.tplink.libtapoiotnetwork.enumerate.EnumTemperatureUnit
        public String getUnitText() {
            return "℃";
        }
    },
    FAHRENHEIT { // from class: com.tplink.libtapoiotnetwork.enumerate.EnumTemperatureUnit.FAHRENHEIT
        @Override // com.tplink.libtapoiotnetwork.enumerate.EnumTemperatureUnit
        public String getUnitText() {
            return "℉";
        }
    };


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String value;

    /* JADX INFO: renamed from: com.tplink.libtapoiotnetwork.enumerate.EnumTemperatureUnit$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: EnumTemperatureUnit.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007¨\u0006\b"}, d2 = {"Lcom/tplink/libtapoiotnetwork/enumerate/EnumTemperatureUnit$a;", "", "", "unit", "Lcom/tplink/libtapoiotnetwork/enumerate/EnumTemperatureUnit;", "a", "<init>", "()V", "libtapoiotnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final EnumTemperatureUnit a(String unit) {
            EnumTemperatureUnit enumTemperatureUnit = EnumTemperatureUnit.FAHRENHEIT;
            return j.c(unit, enumTemperatureUnit.getValue()) ? enumTemperatureUnit : EnumTemperatureUnit.CELSIUS;
        }

        private Companion() {
        }
    }

    /* synthetic */ EnumTemperatureUnit(String str, f fVar) {
        this(str);
    }

    public static final EnumTemperatureUnit fromString(String str) {
        return INSTANCE.a(str);
    }

    public abstract String getUnitText();

    public final String getValue() {
        return this.value;
    }

    EnumTemperatureUnit(String str) {
        this.value = str;
    }
}
