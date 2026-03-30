package com.tplink.libtpnetwork.IoTNetwork.bean.sub.params;

import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import kotlin.Metadata;
import z3.c;

/* JADX INFO: compiled from: TempHumidityParams.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J'\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u001b"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/params/ComfortHumidityConfigParams;", "", "minHumidity", "", "maxHumidity", StreamControlType.NOTIFICATION, "", "(IIZ)V", "getMaxHumidity", "()I", "setMaxHumidity", "(I)V", "getMinHumidity", "setMinHumidity", "getNotification", "()Z", "setNotification", "(Z)V", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class ComfortHumidityConfigParams {

    @c("max_humidity")
    private int maxHumidity;

    @c("min_humidity")
    private int minHumidity;

    @c(StreamControlType.NOTIFICATION)
    private boolean notification;

    public ComfortHumidityConfigParams(int i11, int i12, boolean z11) {
        this.minHumidity = i11;
        this.maxHumidity = i12;
        this.notification = z11;
    }

    public static /* synthetic */ ComfortHumidityConfigParams copy$default(ComfortHumidityConfigParams comfortHumidityConfigParams, int i11, int i12, boolean z11, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = comfortHumidityConfigParams.minHumidity;
        }
        if ((i13 & 2) != 0) {
            i12 = comfortHumidityConfigParams.maxHumidity;
        }
        if ((i13 & 4) != 0) {
            z11 = comfortHumidityConfigParams.notification;
        }
        return comfortHumidityConfigParams.copy(i11, i12, z11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getMinHumidity() {
        return this.minHumidity;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getMaxHumidity() {
        return this.maxHumidity;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getNotification() {
        return this.notification;
    }

    public final ComfortHumidityConfigParams copy(int minHumidity, int maxHumidity, boolean notification) {
        return new ComfortHumidityConfigParams(minHumidity, maxHumidity, notification);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ComfortHumidityConfigParams)) {
            return false;
        }
        ComfortHumidityConfigParams comfortHumidityConfigParams = (ComfortHumidityConfigParams) other;
        return this.minHumidity == comfortHumidityConfigParams.minHumidity && this.maxHumidity == comfortHumidityConfigParams.maxHumidity && this.notification == comfortHumidityConfigParams.notification;
    }

    public final int getMaxHumidity() {
        return this.maxHumidity;
    }

    public final int getMinHumidity() {
        return this.minHumidity;
    }

    public final boolean getNotification() {
        return this.notification;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.minHumidity) * 31) + Integer.hashCode(this.maxHumidity)) * 31;
        boolean z11 = this.notification;
        ?? r12 = z11;
        if (z11) {
            r12 = 1;
        }
        return iHashCode + r12;
    }

    public final void setMaxHumidity(int i11) {
        this.maxHumidity = i11;
    }

    public final void setMinHumidity(int i11) {
        this.minHumidity = i11;
    }

    public final void setNotification(boolean z11) {
        this.notification = z11;
    }

    public String toString() {
        return "ComfortHumidityConfigParams(minHumidity=" + this.minHumidity + ", maxHumidity=" + this.maxHumidity + ", notification=" + this.notification + ')';
    }
}
