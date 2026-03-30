package com.tplink.libtapocameranetwork.model;

import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/ClockStatus;", "", "seconds", "", "localTime", "", "(JLjava/lang/String;)V", "getLocalTime", "()Ljava/lang/String;", "getSeconds", "()J", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class ClockStatus {

    @z3.c("local_time")
    private final String localTime;

    @z3.c("seconds_from_1970")
    private final long seconds;

    public ClockStatus(long j11, String localTime) {
        j.h(localTime, "localTime");
        this.seconds = j11;
        this.localTime = localTime;
    }

    public static /* synthetic */ ClockStatus copy$default(ClockStatus clockStatus, long j11, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            j11 = clockStatus.seconds;
        }
        if ((i11 & 2) != 0) {
            str = clockStatus.localTime;
        }
        return clockStatus.copy(j11, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getSeconds() {
        return this.seconds;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLocalTime() {
        return this.localTime;
    }

    public final ClockStatus copy(long seconds, String localTime) {
        j.h(localTime, "localTime");
        return new ClockStatus(seconds, localTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ClockStatus)) {
            return false;
        }
        ClockStatus clockStatus = (ClockStatus) other;
        return this.seconds == clockStatus.seconds && j.c(this.localTime, clockStatus.localTime);
    }

    public final String getLocalTime() {
        return this.localTime;
    }

    public final long getSeconds() {
        return this.seconds;
    }

    public int hashCode() {
        return (Long.hashCode(this.seconds) * 31) + this.localTime.hashCode();
    }

    public String toString() {
        return "ClockStatus(seconds=" + this.seconds + ", localTime=" + this.localTime + ')';
    }
}
