package com.tplink.libtapocameranetwork.model;

import android.text.TextUtils;
import com.tplinkra.iot.devices.smartplug.impl.model.CurrentSmartMode;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: TypeWrapper.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0001\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u000b"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/NightMode;", "", "raw", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getRaw", "()Ljava/lang/String;", "AUTO", "NIGHT", "DAY", "Companion", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public enum NightMode {
    AUTO(CurrentSmartMode.AUTO_MODE),
    NIGHT("on"),
    DAY("off");


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String raw;

    /* JADX INFO: compiled from: TypeWrapper.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\b"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/NightMode$Companion;", "", "()V", "fromShadow", "Lcom/tplink/libtapocameranetwork/model/NightMode;", "raw", "", "fromString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final NightMode fromShadow(String raw) {
            j.h(raw, "raw");
            return j.c(raw, CurrentSmartMode.AUTO_MODE) ? NightMode.AUTO : TextUtils.equals(raw, "night") ? NightMode.NIGHT : TextUtils.equals(raw, "day") ? NightMode.DAY : NightMode.AUTO;
        }

        public final NightMode fromString(String raw) {
            j.h(raw, "raw");
            for (NightMode nightMode : NightMode.values()) {
                if (j.c(nightMode.getRaw(), raw)) {
                    return nightMode;
                }
            }
            return null;
        }

        private Companion() {
        }
    }

    NightMode(String str) {
        this.raw = str;
    }

    public static final NightMode fromShadow(String str) {
        return INSTANCE.fromShadow(str);
    }

    public static final NightMode fromString(String str) {
        return INSTANCE.fromString(str);
    }

    public final String getRaw() {
        return this.raw;
    }
}
