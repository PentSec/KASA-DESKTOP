package com.tplink.libtpnetwork.robotnetwork.datamodel;

import kotlin.Metadata;
import kotlin.jvm.internal.f;
import z3.c;

/* JADX INFO: compiled from: DataModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J;\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u001b"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/ConsumableResult;", "", "edgeBrushLife", "", "rollBrushLife", "filterLife", "sensorLife", "ragTime", "(IIIII)V", "getEdgeBrushLife", "()I", "getFilterLife", "getRagTime", "getRollBrushLife", "getSensorLife", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class ConsumableResult {

    @c("edge_brush_time")
    private final int edgeBrushLife;

    @c("filter_time")
    private final int filterLife;

    @c("rag_time")
    private final int ragTime;

    @c("roll_brush_time")
    private final int rollBrushLife;

    @c("sensor_time")
    private final int sensorLife;

    public ConsumableResult() {
        this(0, 0, 0, 0, 0, 31, null);
    }

    public static /* synthetic */ ConsumableResult copy$default(ConsumableResult consumableResult, int i11, int i12, int i13, int i14, int i15, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            i11 = consumableResult.edgeBrushLife;
        }
        if ((i16 & 2) != 0) {
            i12 = consumableResult.rollBrushLife;
        }
        int i17 = i12;
        if ((i16 & 4) != 0) {
            i13 = consumableResult.filterLife;
        }
        int i18 = i13;
        if ((i16 & 8) != 0) {
            i14 = consumableResult.sensorLife;
        }
        int i19 = i14;
        if ((i16 & 16) != 0) {
            i15 = consumableResult.ragTime;
        }
        return consumableResult.copy(i11, i17, i18, i19, i15);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getEdgeBrushLife() {
        return this.edgeBrushLife;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getRollBrushLife() {
        return this.rollBrushLife;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getFilterLife() {
        return this.filterLife;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getSensorLife() {
        return this.sensorLife;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getRagTime() {
        return this.ragTime;
    }

    public final ConsumableResult copy(int edgeBrushLife, int rollBrushLife, int filterLife, int sensorLife, int ragTime) {
        return new ConsumableResult(edgeBrushLife, rollBrushLife, filterLife, sensorLife, ragTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConsumableResult)) {
            return false;
        }
        ConsumableResult consumableResult = (ConsumableResult) other;
        return this.edgeBrushLife == consumableResult.edgeBrushLife && this.rollBrushLife == consumableResult.rollBrushLife && this.filterLife == consumableResult.filterLife && this.sensorLife == consumableResult.sensorLife && this.ragTime == consumableResult.ragTime;
    }

    public final int getEdgeBrushLife() {
        return this.edgeBrushLife;
    }

    public final int getFilterLife() {
        return this.filterLife;
    }

    public final int getRagTime() {
        return this.ragTime;
    }

    public final int getRollBrushLife() {
        return this.rollBrushLife;
    }

    public final int getSensorLife() {
        return this.sensorLife;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.edgeBrushLife) * 31) + Integer.hashCode(this.rollBrushLife)) * 31) + Integer.hashCode(this.filterLife)) * 31) + Integer.hashCode(this.sensorLife)) * 31) + Integer.hashCode(this.ragTime);
    }

    public String toString() {
        return "ConsumableResult(edgeBrushLife=" + this.edgeBrushLife + ", rollBrushLife=" + this.rollBrushLife + ", filterLife=" + this.filterLife + ", sensorLife=" + this.sensorLife + ", ragTime=" + this.ragTime + ')';
    }

    public ConsumableResult(int i11, int i12, int i13, int i14, int i15) {
        this.edgeBrushLife = i11;
        this.rollBrushLife = i12;
        this.filterLife = i13;
        this.sensorLife = i14;
        this.ragTime = i15;
    }

    public /* synthetic */ ConsumableResult(int i11, int i12, int i13, int i14, int i15, int i16, f fVar) {
        this((i16 & 1) != 0 ? 0 : i11, (i16 & 2) != 0 ? 0 : i12, (i16 & 4) != 0 ? 0 : i13, (i16 & 8) != 0 ? 0 : i14, (i16 & 16) != 0 ? 0 : i15);
    }
}
