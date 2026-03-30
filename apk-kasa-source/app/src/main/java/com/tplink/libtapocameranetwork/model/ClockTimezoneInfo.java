package com.tplink.libtapocameranetwork.model;

import com.tplinkra.db.android.model.Location;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: ModelAdapter.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/ClockTimezoneInfo;", "", "clockStatus", "Lcom/tplink/libtapocameranetwork/model/ClockStatus;", Location.TIMEZONE, "Lcom/tplink/libtapocameranetwork/model/Timezone;", "(Lcom/tplink/libtapocameranetwork/model/ClockStatus;Lcom/tplink/libtapocameranetwork/model/Timezone;)V", "getClockStatus", "()Lcom/tplink/libtapocameranetwork/model/ClockStatus;", "setClockStatus", "(Lcom/tplink/libtapocameranetwork/model/ClockStatus;)V", "getTimezone", "()Lcom/tplink/libtapocameranetwork/model/Timezone;", "setTimezone", "(Lcom/tplink/libtapocameranetwork/model/Timezone;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class ClockTimezoneInfo {
    private ClockStatus clockStatus;
    private Timezone timezone;

    public ClockTimezoneInfo(ClockStatus clockStatus, Timezone timezone) {
        this.clockStatus = clockStatus;
        this.timezone = timezone;
    }

    public static /* synthetic */ ClockTimezoneInfo copy$default(ClockTimezoneInfo clockTimezoneInfo, ClockStatus clockStatus, Timezone timezone, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            clockStatus = clockTimezoneInfo.clockStatus;
        }
        if ((i11 & 2) != 0) {
            timezone = clockTimezoneInfo.timezone;
        }
        return clockTimezoneInfo.copy(clockStatus, timezone);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ClockStatus getClockStatus() {
        return this.clockStatus;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Timezone getTimezone() {
        return this.timezone;
    }

    public final ClockTimezoneInfo copy(ClockStatus clockStatus, Timezone timezone) {
        return new ClockTimezoneInfo(clockStatus, timezone);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ClockTimezoneInfo)) {
            return false;
        }
        ClockTimezoneInfo clockTimezoneInfo = (ClockTimezoneInfo) other;
        return j.c(this.clockStatus, clockTimezoneInfo.clockStatus) && j.c(this.timezone, clockTimezoneInfo.timezone);
    }

    public final ClockStatus getClockStatus() {
        return this.clockStatus;
    }

    public final Timezone getTimezone() {
        return this.timezone;
    }

    public int hashCode() {
        ClockStatus clockStatus = this.clockStatus;
        int iHashCode = (clockStatus == null ? 0 : clockStatus.hashCode()) * 31;
        Timezone timezone = this.timezone;
        return iHashCode + (timezone != null ? timezone.hashCode() : 0);
    }

    public final void setClockStatus(ClockStatus clockStatus) {
        this.clockStatus = clockStatus;
    }

    public final void setTimezone(Timezone timezone) {
        this.timezone = timezone;
    }

    public String toString() {
        return "ClockTimezoneInfo(clockStatus=" + this.clockStatus + ", timezone=" + this.timezone + ')';
    }
}
