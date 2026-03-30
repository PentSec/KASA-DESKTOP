package com.tplink.libtapocameranetwork.model;

import kotlin.Metadata;
import kotlin.jvm.internal.f;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005B'\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0002\u0010\tB3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0002\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J;\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010¨\u0006!"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/SnapshotPlaybackFilter;", "", "startTime", "", "endTime", "(JJ)V", "startIndex", "", "endIndex", "(JJII)V", "channel", "(JJIII)V", "getChannel", "()I", "getEndIndex", "getEndTime", "()J", "setEndTime", "(J)V", "getStartIndex", "getStartTime", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class SnapshotPlaybackFilter {
    private final int channel;

    @z3.c("end_index")
    private final int endIndex;

    @z3.c("end_time")
    private long endTime;

    @z3.c("start_index")
    private final int startIndex;

    @z3.c("start_time")
    private final long startTime;

    public SnapshotPlaybackFilter(long j11, long j12, int i11, int i12, int i13) {
        this.startTime = j11;
        this.endTime = j12;
        this.channel = i11;
        this.startIndex = i12;
        this.endIndex = i13;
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
    public final int getChannel() {
        return this.channel;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getStartIndex() {
        return this.startIndex;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getEndIndex() {
        return this.endIndex;
    }

    public final SnapshotPlaybackFilter copy(long startTime, long endTime, int channel, int startIndex, int endIndex) {
        return new SnapshotPlaybackFilter(startTime, endTime, channel, startIndex, endIndex);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SnapshotPlaybackFilter)) {
            return false;
        }
        SnapshotPlaybackFilter snapshotPlaybackFilter = (SnapshotPlaybackFilter) other;
        return this.startTime == snapshotPlaybackFilter.startTime && this.endTime == snapshotPlaybackFilter.endTime && this.channel == snapshotPlaybackFilter.channel && this.startIndex == snapshotPlaybackFilter.startIndex && this.endIndex == snapshotPlaybackFilter.endIndex;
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

    public final int getStartIndex() {
        return this.startIndex;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public int hashCode() {
        return (((((((Long.hashCode(this.startTime) * 31) + Long.hashCode(this.endTime)) * 31) + Integer.hashCode(this.channel)) * 31) + Integer.hashCode(this.startIndex)) * 31) + Integer.hashCode(this.endIndex);
    }

    public final void setEndTime(long j11) {
        this.endTime = j11;
    }

    public String toString() {
        return "SnapshotPlaybackFilter(startTime=" + this.startTime + ", endTime=" + this.endTime + ", channel=" + this.channel + ", startIndex=" + this.startIndex + ", endIndex=" + this.endIndex + ')';
    }

    public /* synthetic */ SnapshotPlaybackFilter(long j11, long j12, int i11, int i12, int i13, int i14, f fVar) {
        this(j11, j12, (i14 & 4) != 0 ? 0 : i11, (i14 & 8) != 0 ? 0 : i12, (i14 & 16) != 0 ? 99 : i13);
    }

    public SnapshotPlaybackFilter(long j11, long j12) {
        this(j11, j12, 0, 0, 99);
    }

    public SnapshotPlaybackFilter(long j11, long j12, int i11, int i12) {
        this(j11, j12, 0, i11, i12);
    }
}
