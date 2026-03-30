package com.tplink.libtapocameranetwork.model;

import com.tplinkra.iot.events.EventConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: TypeWrapper.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\n"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/OptionSwitch;", "", "raw", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getRaw", "()Ljava/lang/String;", EventConstants.Device.NAME_ON, EventConstants.Device.NAME_OFF, "Companion", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public enum OptionSwitch {
    ON { // from class: com.tplink.libtapocameranetwork.model.OptionSwitch.ON
        @Override // java.lang.Enum
        public String toString() {
            return getRaw();
        }
    },
    OFF { // from class: com.tplink.libtapocameranetwork.model.OptionSwitch.OFF
        @Override // java.lang.Enum
        public String toString() {
            return getRaw();
        }
    };


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String raw;

    /* JADX INFO: compiled from: TypeWrapper.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\tH\u0007J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tH\u0007J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tH\u0007¨\u0006\u000b"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/OptionSwitch$Companion;", "", "()V", "fromBoolean", "Lcom/tplink/libtapocameranetwork/model/OptionSwitch;", "isOn", "", "fromString", "raw", "", "isOff", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final OptionSwitch fromBoolean(boolean isOn) {
            return isOn ? OptionSwitch.ON : OptionSwitch.OFF;
        }

        public final OptionSwitch fromString(String raw) {
            j.h(raw, "raw");
            for (OptionSwitch optionSwitch : OptionSwitch.values()) {
                if (j.c(optionSwitch.getRaw(), raw)) {
                    return optionSwitch;
                }
            }
            return null;
        }

        public final boolean isOff(String raw) {
            j.h(raw, "raw");
            return fromString(raw) == OptionSwitch.OFF;
        }

        public final boolean isOn(String raw) {
            j.h(raw, "raw");
            return fromString(raw) == OptionSwitch.ON;
        }

        private Companion() {
        }
    }

    /* synthetic */ OptionSwitch(String str, f fVar) {
        this(str);
    }

    public static final OptionSwitch fromBoolean(boolean z11) {
        return INSTANCE.fromBoolean(z11);
    }

    public static final OptionSwitch fromString(String str) {
        return INSTANCE.fromString(str);
    }

    public static final boolean isOff(String str) {
        return INSTANCE.isOff(str);
    }

    public static final boolean isOn(String str) {
        return INSTANCE.isOn(str);
    }

    public final String getRaw() {
        return this.raw;
    }

    OptionSwitch(String str) {
        this.raw = str;
    }
}
