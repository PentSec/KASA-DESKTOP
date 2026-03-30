package com.tplink.libtapocameranetwork.model;

import com.tplinkra.db.android.model.Location;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: ModelAdapter.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006 "}, d2 = {"Lcom/tplink/libtapocameranetwork/model/ClockTimezoneDstStatus;", "", "clockStatus", "Lcom/tplink/libtapocameranetwork/model/ClockStatus;", Location.TIMEZONE, "Lcom/tplink/libtapocameranetwork/model/Timezone;", "dstInfo", "Lcom/tplink/libtapocameranetwork/model/DstInfo;", "(Lcom/tplink/libtapocameranetwork/model/ClockStatus;Lcom/tplink/libtapocameranetwork/model/Timezone;Lcom/tplink/libtapocameranetwork/model/DstInfo;)V", "getClockStatus", "()Lcom/tplink/libtapocameranetwork/model/ClockStatus;", "setClockStatus", "(Lcom/tplink/libtapocameranetwork/model/ClockStatus;)V", "getDstInfo", "()Lcom/tplink/libtapocameranetwork/model/DstInfo;", "setDstInfo", "(Lcom/tplink/libtapocameranetwork/model/DstInfo;)V", "getTimezone", "()Lcom/tplink/libtapocameranetwork/model/Timezone;", "setTimezone", "(Lcom/tplink/libtapocameranetwork/model/Timezone;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class ClockTimezoneDstStatus {
    private ClockStatus clockStatus;
    private DstInfo dstInfo;
    private Timezone timezone;

    public ClockTimezoneDstStatus(ClockStatus clockStatus, Timezone timezone, DstInfo dstInfo) {
        this.clockStatus = clockStatus;
        this.timezone = timezone;
        this.dstInfo = dstInfo;
    }

    public static /* synthetic */ ClockTimezoneDstStatus copy$default(ClockTimezoneDstStatus clockTimezoneDstStatus, ClockStatus clockStatus, Timezone timezone, DstInfo dstInfo, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            clockStatus = clockTimezoneDstStatus.clockStatus;
        }
        if ((i11 & 2) != 0) {
            timezone = clockTimezoneDstStatus.timezone;
        }
        if ((i11 & 4) != 0) {
            dstInfo = clockTimezoneDstStatus.dstInfo;
        }
        return clockTimezoneDstStatus.copy(clockStatus, timezone, dstInfo);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ClockStatus getClockStatus() {
        return this.clockStatus;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Timezone getTimezone() {
        return this.timezone;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final DstInfo getDstInfo() {
        return this.dstInfo;
    }

    public final ClockTimezoneDstStatus copy(ClockStatus clockStatus, Timezone timezone, DstInfo dstInfo) {
        return new ClockTimezoneDstStatus(clockStatus, timezone, dstInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ClockTimezoneDstStatus)) {
            return false;
        }
        ClockTimezoneDstStatus clockTimezoneDstStatus = (ClockTimezoneDstStatus) other;
        return j.c(this.clockStatus, clockTimezoneDstStatus.clockStatus) && j.c(this.timezone, clockTimezoneDstStatus.timezone) && j.c(this.dstInfo, clockTimezoneDstStatus.dstInfo);
    }

    public final ClockStatus getClockStatus() {
        return this.clockStatus;
    }

    public final DstInfo getDstInfo() {
        return this.dstInfo;
    }

    public final Timezone getTimezone() {
        return this.timezone;
    }

    public int hashCode() {
        ClockStatus clockStatus = this.clockStatus;
        int iHashCode = (clockStatus == null ? 0 : clockStatus.hashCode()) * 31;
        Timezone timezone = this.timezone;
        int iHashCode2 = (iHashCode + (timezone == null ? 0 : timezone.hashCode())) * 31;
        DstInfo dstInfo = this.dstInfo;
        return iHashCode2 + (dstInfo != null ? dstInfo.hashCode() : 0);
    }

    public final void setClockStatus(ClockStatus clockStatus) {
        this.clockStatus = clockStatus;
    }

    public final void setDstInfo(DstInfo dstInfo) {
        this.dstInfo = dstInfo;
    }

    public final void setTimezone(Timezone timezone) {
        this.timezone = timezone;
    }

    public String toString() {
        return "ClockTimezoneDstStatus(clockStatus=" + this.clockStatus + ", timezone=" + this.timezone + ", dstInfo=" + this.dstInfo + ')';
    }
}
