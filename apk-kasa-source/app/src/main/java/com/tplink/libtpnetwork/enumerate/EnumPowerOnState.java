package com.tplink.libtpnetwork.enumerate;

import kotlin.Metadata;

/* JADX INFO: compiled from: EnumPowerOnState.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/tplink/libtpnetwork/enumerate/EnumPowerOnState;", "", "", "type", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "LAST_STATES", "ALWAYS_ON", "ALWAYS_OFF", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public enum EnumPowerOnState {
    LAST_STATES("last_states"),
    ALWAYS_ON("custom"),
    ALWAYS_OFF("custom");

    private final String type;

    EnumPowerOnState(String str) {
        this.type = str;
    }

    public final String getType() {
        return this.type;
    }
}
