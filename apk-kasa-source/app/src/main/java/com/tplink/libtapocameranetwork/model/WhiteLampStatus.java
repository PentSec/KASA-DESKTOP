package com.tplink.libtapocameranetwork.model;

import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u0010\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0007J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0007J&\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\rJ\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\t\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/WhiteLampStatus;", "", "status", "", "restTime", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "getRestTime", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getStatus", "component1", "component2", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/tplink/libtapocameranetwork/model/WhiteLampStatus;", "equals", "", "other", "hashCode", "toString", "", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class WhiteLampStatus {

    @z3.c("rest_time")
    private final Integer restTime;

    @z3.c("status")
    private final Integer status;

    public WhiteLampStatus(Integer num, Integer num2) {
        this.status = num;
        this.restTime = num2;
    }

    public static /* synthetic */ WhiteLampStatus copy$default(WhiteLampStatus whiteLampStatus, Integer num, Integer num2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = whiteLampStatus.status;
        }
        if ((i11 & 2) != 0) {
            num2 = whiteLampStatus.restTime;
        }
        return whiteLampStatus.copy(num, num2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getRestTime() {
        return this.restTime;
    }

    public final WhiteLampStatus copy(Integer status, Integer restTime) {
        return new WhiteLampStatus(status, restTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WhiteLampStatus)) {
            return false;
        }
        WhiteLampStatus whiteLampStatus = (WhiteLampStatus) other;
        return j.c(this.status, whiteLampStatus.status) && j.c(this.restTime, whiteLampStatus.restTime);
    }

    public final Integer getRestTime() {
        return this.restTime;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public int hashCode() {
        Integer num = this.status;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.restTime;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        return "WhiteLampStatus(status=" + this.status + ", restTime=" + this.restTime + ')';
    }
}
