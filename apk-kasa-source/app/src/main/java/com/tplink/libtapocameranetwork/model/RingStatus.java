package com.tplink.libtapocameranetwork.model;

import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: DoorBellModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006B\u001b\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\bB#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\tJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J2\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\"\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u000e\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR \u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/RingStatus;", "", "status", "", "remainingTime", "", "(Ljava/lang/String;Ljava/lang/Integer;)V", "ringType", "(Ljava/lang/String;Ljava/lang/String;)V", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "getRemainingTime", "()Ljava/lang/Integer;", "setRemainingTime", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getRingType", "()Ljava/lang/String;", "setRingType", "(Ljava/lang/String;)V", "getStatus", "setStatus", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lcom/tplink/libtapocameranetwork/model/RingStatus;", "equals", "", "other", "hashCode", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class RingStatus {

    @z3.c("time_left")
    private Integer remainingTime;

    @z3.c("ring_type")
    private String ringType;

    @z3.c("status")
    private String status;

    public RingStatus(String str, Integer num, String str2) {
        this.status = str;
        this.remainingTime = num;
        this.ringType = str2;
    }

    public static /* synthetic */ RingStatus copy$default(RingStatus ringStatus, String str, Integer num, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = ringStatus.status;
        }
        if ((i11 & 2) != 0) {
            num = ringStatus.remainingTime;
        }
        if ((i11 & 4) != 0) {
            str2 = ringStatus.ringType;
        }
        return ringStatus.copy(str, num, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getRemainingTime() {
        return this.remainingTime;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRingType() {
        return this.ringType;
    }

    public final RingStatus copy(String status, Integer remainingTime, String ringType) {
        return new RingStatus(status, remainingTime, ringType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RingStatus)) {
            return false;
        }
        RingStatus ringStatus = (RingStatus) other;
        return j.c(this.status, ringStatus.status) && j.c(this.remainingTime, ringStatus.remainingTime) && j.c(this.ringType, ringStatus.ringType);
    }

    public final Integer getRemainingTime() {
        return this.remainingTime;
    }

    public final String getRingType() {
        return this.ringType;
    }

    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        String str = this.status;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.remainingTime;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.ringType;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setRemainingTime(Integer num) {
        this.remainingTime = num;
    }

    public final void setRingType(String str) {
        this.ringType = str;
    }

    public final void setStatus(String str) {
        this.status = str;
    }

    public String toString() {
        return "RingStatus(status=" + this.status + ", remainingTime=" + this.remainingTime + ", ringType=" + this.ringType + ')';
    }

    public RingStatus(String str, Integer num) {
        this(str, num, null);
    }

    public RingStatus(String str, String str2) {
        this(str, null, str2);
    }
}
