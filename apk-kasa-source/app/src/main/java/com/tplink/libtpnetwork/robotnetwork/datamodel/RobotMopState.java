package com.tplink.libtpnetwork.robotnetwork.datamodel;

import kotlin.Metadata;
import z3.c;

/* JADX INFO: compiled from: DataModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u0011"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotMopState;", "", "mopEquipped", "", "(Z)V", "getMopEquipped", "()Z", "setMopEquipped", "component1", "copy", "equals", "other", "hashCode", "", "toString", "", "Companion", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class RobotMopState {
    public static final String MOP_STATE = "mop_state";

    @c(MOP_STATE)
    private boolean mopEquipped;

    public RobotMopState(boolean z11) {
        this.mopEquipped = z11;
    }

    public static /* synthetic */ RobotMopState copy$default(RobotMopState robotMopState, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = robotMopState.mopEquipped;
        }
        return robotMopState.copy(z11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getMopEquipped() {
        return this.mopEquipped;
    }

    public final RobotMopState copy(boolean mopEquipped) {
        return new RobotMopState(mopEquipped);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof RobotMopState) && this.mopEquipped == ((RobotMopState) other).mopEquipped;
    }

    public final boolean getMopEquipped() {
        return this.mopEquipped;
    }

    public int hashCode() {
        boolean z11 = this.mopEquipped;
        if (z11) {
            return 1;
        }
        return z11 ? 1 : 0;
    }

    public final void setMopEquipped(boolean z11) {
        this.mopEquipped = z11;
    }

    public String toString() {
        return "RobotMopState(mopEquipped=" + this.mopEquipped + ')';
    }
}
