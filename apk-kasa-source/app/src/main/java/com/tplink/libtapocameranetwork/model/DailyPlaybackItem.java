package com.tplink.libtapocameranetwork.model;

import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/DailyPlaybackItem;", "", "startTime", "", "endTime", "type", "", "(JJLjava/lang/String;)V", "getEndTime", "()J", "getStartTime", "getType", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class DailyPlaybackItem {
    private final long endTime;
    private final long startTime;

    @z3.c("vedio_type")
    private final String type;

    public DailyPlaybackItem(long j11, long j12, String type) {
        j.h(type, "type");
        this.startTime = j11;
        this.endTime = j12;
        this.type = type;
    }

    public static /* synthetic */ DailyPlaybackItem copy$default(DailyPlaybackItem dailyPlaybackItem, long j11, long j12, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            j11 = dailyPlaybackItem.startTime;
        }
        long j13 = j11;
        if ((i11 & 2) != 0) {
            j12 = dailyPlaybackItem.endTime;
        }
        long j14 = j12;
        if ((i11 & 4) != 0) {
            str = dailyPlaybackItem.type;
        }
        return dailyPlaybackItem.copy(j13, j14, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getStartTime() {
        return this.startTime;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getEndTime() {
        return this.endTime;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getType() {
        return this.type;
    }

    public final DailyPlaybackItem copy(long startTime, long endTime, String type) {
        j.h(type, "type");
        return new DailyPlaybackItem(startTime, endTime, type);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DailyPlaybackItem)) {
            return false;
        }
        DailyPlaybackItem dailyPlaybackItem = (DailyPlaybackItem) other;
        return this.startTime == dailyPlaybackItem.startTime && this.endTime == dailyPlaybackItem.endTime && j.c(this.type, dailyPlaybackItem.type);
    }

    public final long getEndTime() {
        return this.endTime;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        return (((Long.hashCode(this.startTime) * 31) + Long.hashCode(this.endTime)) * 31) + this.type.hashCode();
    }

    public String toString() {
        return "DailyPlaybackItem(startTime=" + this.startTime + ", endTime=" + this.endTime + ", type=" + this.type + ')';
    }
}
