package com.tplink.libtapocameranetwork.model;

import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: DoorBellModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004B\u000f\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0015\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0006HÖ\u0001R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/WakeUpConfig;", "", "type", "Lcom/tplink/libtapocameranetwork/model/WakeUpEnum;", "(Lcom/tplink/libtapocameranetwork/model/WakeUpEnum;)V", "wakeUpType", "", "(Ljava/lang/String;)V", "getWakeUpType", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class WakeUpConfig {

    @z3.c("wake_up_type")
    private final String wakeUpType;

    public WakeUpConfig(String str) {
        this.wakeUpType = str;
    }

    public static /* synthetic */ WakeUpConfig copy$default(WakeUpConfig wakeUpConfig, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = wakeUpConfig.wakeUpType;
        }
        return wakeUpConfig.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getWakeUpType() {
        return this.wakeUpType;
    }

    public final WakeUpConfig copy(String wakeUpType) {
        return new WakeUpConfig(wakeUpType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof WakeUpConfig) && j.c(this.wakeUpType, ((WakeUpConfig) other).wakeUpType);
    }

    public final String getWakeUpType() {
        return this.wakeUpType;
    }

    public int hashCode() {
        String str = this.wakeUpType;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return "WakeUpConfig(wakeUpType=" + this.wakeUpType + ')';
    }

    public WakeUpConfig(WakeUpEnum wakeUpEnum) {
        this(wakeUpEnum != null ? wakeUpEnum.getValue() : null);
    }
}
