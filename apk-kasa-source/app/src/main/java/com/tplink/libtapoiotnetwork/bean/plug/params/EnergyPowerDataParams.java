package com.tplink.libtapoiotnetwork.bean.plug.params;

import kotlin.Metadata;
import z3.c;

/* JADX INFO: compiled from: EnergyPowerDataParams.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/tplink/libtapoiotnetwork/bean/plug/params/EnergyPowerDataParams;", "", "startTimestamp", "", "endTimestamp", "interval", "", "(JJI)V", "getEndTimestamp", "()J", "setEndTimestamp", "(J)V", "getInterval", "()I", "getStartTimestamp", "setStartTimestamp", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "libtapoiotnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class EnergyPowerDataParams {

    @c("end_timestamp")
    private long endTimestamp;

    @c("interval")
    private final int interval;

    @c("start_timestamp")
    private long startTimestamp;

    public EnergyPowerDataParams(long j11, long j12, int i11) {
        this.startTimestamp = j11;
        this.endTimestamp = j12;
        this.interval = i11;
    }

    public static /* synthetic */ EnergyPowerDataParams copy$default(EnergyPowerDataParams energyPowerDataParams, long j11, long j12, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            j11 = energyPowerDataParams.startTimestamp;
        }
        long j13 = j11;
        if ((i12 & 2) != 0) {
            j12 = energyPowerDataParams.endTimestamp;
        }
        long j14 = j12;
        if ((i12 & 4) != 0) {
            i11 = energyPowerDataParams.interval;
        }
        return energyPowerDataParams.copy(j13, j14, i11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getStartTimestamp() {
        return this.startTimestamp;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getEndTimestamp() {
        return this.endTimestamp;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getInterval() {
        return this.interval;
    }

    public final EnergyPowerDataParams copy(long startTimestamp, long endTimestamp, int interval) {
        return new EnergyPowerDataParams(startTimestamp, endTimestamp, interval);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EnergyPowerDataParams)) {
            return false;
        }
        EnergyPowerDataParams energyPowerDataParams = (EnergyPowerDataParams) other;
        return this.startTimestamp == energyPowerDataParams.startTimestamp && this.endTimestamp == energyPowerDataParams.endTimestamp && this.interval == energyPowerDataParams.interval;
    }

    public final long getEndTimestamp() {
        return this.endTimestamp;
    }

    public final int getInterval() {
        return this.interval;
    }

    public final long getStartTimestamp() {
        return this.startTimestamp;
    }

    public int hashCode() {
        return (((Long.hashCode(this.startTimestamp) * 31) + Long.hashCode(this.endTimestamp)) * 31) + Integer.hashCode(this.interval);
    }

    public final void setEndTimestamp(long j11) {
        this.endTimestamp = j11;
    }

    public final void setStartTimestamp(long j11) {
        this.startTimestamp = j11;
    }

    public String toString() {
        return "EnergyPowerDataParams(startTimestamp=" + this.startTimestamp + ", endTimestamp=" + this.endTimestamp + ", interval=" + this.interval + ')';
    }
}
