package com.tplink.libtpnetwork.IoTNetwork.bean.plug.result;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: EnergyPowerDataResult.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\bHÆ\u0003J7\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\bHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u001c\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\r¨\u0006\u001c"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/plug/result/EnergyPowerDataResult;", "", "startTimestamp", "", "endTimestamp", "interval", "", "data", "", "(JJILjava/util/List;)V", "getData", "()Ljava/util/List;", "getEndTimestamp", "()J", "getInterval", "()I", "getStartTimestamp", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class EnergyPowerDataResult {

    @c("data")
    private final List<Integer> data;

    @c("end_timestamp")
    private final long endTimestamp;

    @c("interval")
    private final int interval;

    @c("start_timestamp")
    private final long startTimestamp;

    public EnergyPowerDataResult(long j11, long j12, int i11, List<Integer> data) {
        j.h(data, "data");
        this.startTimestamp = j11;
        this.endTimestamp = j12;
        this.interval = i11;
        this.data = data;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EnergyPowerDataResult copy$default(EnergyPowerDataResult energyPowerDataResult, long j11, long j12, int i11, List list, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            j11 = energyPowerDataResult.startTimestamp;
        }
        long j13 = j11;
        if ((i12 & 2) != 0) {
            j12 = energyPowerDataResult.endTimestamp;
        }
        long j14 = j12;
        if ((i12 & 4) != 0) {
            i11 = energyPowerDataResult.interval;
        }
        int i13 = i11;
        if ((i12 & 8) != 0) {
            list = energyPowerDataResult.data;
        }
        return energyPowerDataResult.copy(j13, j14, i13, list);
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

    public final List<Integer> component4() {
        return this.data;
    }

    public final EnergyPowerDataResult copy(long startTimestamp, long endTimestamp, int interval, List<Integer> data) {
        j.h(data, "data");
        return new EnergyPowerDataResult(startTimestamp, endTimestamp, interval, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EnergyPowerDataResult)) {
            return false;
        }
        EnergyPowerDataResult energyPowerDataResult = (EnergyPowerDataResult) other;
        return this.startTimestamp == energyPowerDataResult.startTimestamp && this.endTimestamp == energyPowerDataResult.endTimestamp && this.interval == energyPowerDataResult.interval && j.c(this.data, energyPowerDataResult.data);
    }

    public final List<Integer> getData() {
        return this.data;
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
        return (((((Long.hashCode(this.startTimestamp) * 31) + Long.hashCode(this.endTimestamp)) * 31) + Integer.hashCode(this.interval)) * 31) + this.data.hashCode();
    }

    public String toString() {
        return "EnergyPowerDataResult(startTimestamp=" + this.startTimestamp + ", endTimestamp=" + this.endTimestamp + ", interval=" + this.interval + ", data=" + this.data + ')';
    }
}
