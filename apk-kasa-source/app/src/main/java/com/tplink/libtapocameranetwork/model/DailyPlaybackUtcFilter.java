package com.tplink.libtapocameranetwork.model;

import kotlin.Metadata;
import kotlin.jvm.internal.f;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007B/\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0002\u0010\nB;\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003¢\u0006\u0002\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003JE\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\u0003HÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u001e\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012¨\u0006%"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/DailyPlaybackUtcFilter;", "", "userId", "", "startTime", "", "endTime", "(IJJ)V", "startIndex", "endIndex", "(IJJII)V", "id", "channel", "(IJJIII)V", "getChannel", "()I", "getEndIndex", "getEndTime", "()J", "setEndTime", "(J)V", "getId", "getStartIndex", "getStartTime", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class DailyPlaybackUtcFilter {
    private final int channel;

    @z3.c("end_index")
    private final int endIndex;

    @z3.c("end_time")
    private long endTime;
    private final int id;

    @z3.c("start_index")
    private final int startIndex;

    @z3.c("start_time")
    private final long startTime;

    public DailyPlaybackUtcFilter(int i11, long j11, long j12, int i12, int i13, int i14) {
        this.id = i11;
        this.startTime = j11;
        this.endTime = j12;
        this.channel = i12;
        this.startIndex = i13;
        this.endIndex = i14;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getStartTime() {
        return this.startTime;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getEndTime() {
        return this.endTime;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getChannel() {
        return this.channel;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getStartIndex() {
        return this.startIndex;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getEndIndex() {
        return this.endIndex;
    }

    public final DailyPlaybackUtcFilter copy(int id2, long startTime, long endTime, int channel, int startIndex, int endIndex) {
        return new DailyPlaybackUtcFilter(id2, startTime, endTime, channel, startIndex, endIndex);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DailyPlaybackUtcFilter)) {
            return false;
        }
        DailyPlaybackUtcFilter dailyPlaybackUtcFilter = (DailyPlaybackUtcFilter) other;
        return this.id == dailyPlaybackUtcFilter.id && this.startTime == dailyPlaybackUtcFilter.startTime && this.endTime == dailyPlaybackUtcFilter.endTime && this.channel == dailyPlaybackUtcFilter.channel && this.startIndex == dailyPlaybackUtcFilter.startIndex && this.endIndex == dailyPlaybackUtcFilter.endIndex;
    }

    public final int getChannel() {
        return this.channel;
    }

    public final int getEndIndex() {
        return this.endIndex;
    }

    public final long getEndTime() {
        return this.endTime;
    }

    public final int getId() {
        return this.id;
    }

    public final int getStartIndex() {
        return this.startIndex;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.id) * 31) + Long.hashCode(this.startTime)) * 31) + Long.hashCode(this.endTime)) * 31) + Integer.hashCode(this.channel)) * 31) + Integer.hashCode(this.startIndex)) * 31) + Integer.hashCode(this.endIndex);
    }

    public final void setEndTime(long j11) {
        this.endTime = j11;
    }

    public String toString() {
        return "DailyPlaybackUtcFilter(id=" + this.id + ", startTime=" + this.startTime + ", endTime=" + this.endTime + ", channel=" + this.channel + ", startIndex=" + this.startIndex + ", endIndex=" + this.endIndex + ')';
    }

    public /* synthetic */ DailyPlaybackUtcFilter(int i11, long j11, long j12, int i12, int i13, int i14, int i15, f fVar) {
        this(i11, j11, j12, (i15 & 8) != 0 ? 0 : i12, (i15 & 16) != 0 ? 0 : i13, (i15 & 32) != 0 ? 99 : i14);
    }

    public DailyPlaybackUtcFilter(int i11, long j11, long j12) {
        this(i11, j11, j12, 0, 0, 99);
    }

    public DailyPlaybackUtcFilter(int i11, long j11, long j12, int i12, int i13) {
        this(i11, j11, j12, 0, i12, i13);
    }
}
