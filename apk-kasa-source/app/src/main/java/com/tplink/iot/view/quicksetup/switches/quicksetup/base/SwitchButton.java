package com.tplink.iot.view.quicksetup.switches.quicksetup.base;

import kotlin.Metadata;
import kotlin.jvm.internal.f;

/* JADX INFO: compiled from: SwitchButton.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/tplink/iot/view/quicksetup/switches/quicksetup/base/SwitchButton;", "", "", "pos", "I", "getPos", "()I", "<init>", "(Ljava/lang/String;II)V", "Companion", "a", "FIRST", "SECOND", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public enum SwitchButton {
    FIRST(1),
    SECOND(2);


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final int pos;

    /* JADX INFO: renamed from: com.tplink.iot.view.quicksetup.switches.quicksetup.base.SwitchButton$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SwitchButton.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¨\u0006\b"}, d2 = {"Lcom/tplink/iot/view/quicksetup/switches/quicksetup/base/SwitchButton$a;", "", "", "position", "Lcom/tplink/iot/view/quicksetup/switches/quicksetup/base/SwitchButton;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final SwitchButton a(int position) {
            for (SwitchButton switchButton : SwitchButton.values()) {
                if (switchButton.getPos() == position) {
                    return switchButton;
                }
            }
            return null;
        }

        private Companion() {
        }
    }

    SwitchButton(int i11) {
        this.pos = i11;
    }

    public static final SwitchButton fromInt(int i11) {
        return INSTANCE.a(i11);
    }

    public final int getPos() {
        return this.pos;
    }
}
