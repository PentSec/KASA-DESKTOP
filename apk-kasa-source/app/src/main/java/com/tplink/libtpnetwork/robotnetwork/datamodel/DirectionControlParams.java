package com.tplink.libtpnetwork.robotnetwork.datamodel;

import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: DataModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\bJ$\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/DirectionControlParams;", "", "direction", "", "control", "", "(ILjava/lang/Boolean;)V", "getControl", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getDirection", "()I", "component1", "component2", "copy", "(ILjava/lang/Boolean;)Lcom/tplink/libtpnetwork/robotnetwork/datamodel/DirectionControlParams;", "equals", "other", "hashCode", "toString", "", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class DirectionControlParams {

    @c("control")
    private final Boolean control;

    @c("direction")
    private final int direction;

    public DirectionControlParams(int i11, Boolean bool) {
        this.direction = i11;
        this.control = bool;
    }

    public static /* synthetic */ DirectionControlParams copy$default(DirectionControlParams directionControlParams, int i11, Boolean bool, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = directionControlParams.direction;
        }
        if ((i12 & 2) != 0) {
            bool = directionControlParams.control;
        }
        return directionControlParams.copy(i11, bool);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getDirection() {
        return this.direction;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getControl() {
        return this.control;
    }

    public final DirectionControlParams copy(int direction, Boolean control) {
        return new DirectionControlParams(direction, control);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DirectionControlParams)) {
            return false;
        }
        DirectionControlParams directionControlParams = (DirectionControlParams) other;
        return this.direction == directionControlParams.direction && j.c(this.control, directionControlParams.control);
    }

    public final Boolean getControl() {
        return this.control;
    }

    public final int getDirection() {
        return this.direction;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.direction) * 31;
        Boolean bool = this.control;
        return iHashCode + (bool == null ? 0 : bool.hashCode());
    }

    public String toString() {
        return "DirectionControlParams(direction=" + this.direction + ", control=" + this.control + ')';
    }

    public /* synthetic */ DirectionControlParams(int i11, Boolean bool, int i12, f fVar) {
        this(i11, (i12 & 2) != 0 ? null : bool);
    }
}
