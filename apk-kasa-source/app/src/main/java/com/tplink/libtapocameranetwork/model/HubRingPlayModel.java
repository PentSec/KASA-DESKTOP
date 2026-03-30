package com.tplink.libtapocameranetwork.model;

import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: DoorBellModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/HubRingPlayModel;", "", "ringStatus", "Lcom/tplink/libtapocameranetwork/model/RingStatus;", "(Lcom/tplink/libtapocameranetwork/model/RingStatus;)V", "getRingStatus", "()Lcom/tplink/libtapocameranetwork/model/RingStatus;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class HubRingPlayModel {

    @z3.c("hub_ring")
    private final RingStatus ringStatus;

    public HubRingPlayModel(RingStatus ringStatus) {
        this.ringStatus = ringStatus;
    }

    public static /* synthetic */ HubRingPlayModel copy$default(HubRingPlayModel hubRingPlayModel, RingStatus ringStatus, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            ringStatus = hubRingPlayModel.ringStatus;
        }
        return hubRingPlayModel.copy(ringStatus);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final RingStatus getRingStatus() {
        return this.ringStatus;
    }

    public final HubRingPlayModel copy(RingStatus ringStatus) {
        return new HubRingPlayModel(ringStatus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof HubRingPlayModel) && j.c(this.ringStatus, ((HubRingPlayModel) other).ringStatus);
    }

    public final RingStatus getRingStatus() {
        return this.ringStatus;
    }

    public int hashCode() {
        RingStatus ringStatus = this.ringStatus;
        if (ringStatus == null) {
            return 0;
        }
        return ringStatus.hashCode();
    }

    public String toString() {
        return "HubRingPlayModel(ringStatus=" + this.ringStatus + ')';
    }
}
