package com.tplink.libtapocameranetwork.model;

import androidx.core.provider.FontsContractCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\tHÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001b\u001a\u00020\tHÖ\u0001R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/SnapshotPlaybackItem;", "", "startTime", "", "endTime", "type", "", "(JJI)V", "fileId", "", "(JJILjava/lang/String;)V", "getEndTime", "()J", "getFileId", "()Ljava/lang/String;", "getStartTime", "getType", "()I", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class SnapshotPlaybackItem {

    @z3.c("end_time")
    private final long endTime;

    @z3.c(FontsContractCompat.Columns.FILE_ID)
    private final String fileId;

    @z3.c("start_time")
    private final long startTime;

    @z3.c("alarm_type")
    private final int type;

    public SnapshotPlaybackItem(long j11, long j12, int i11, String fileId) {
        j.h(fileId, "fileId");
        this.startTime = j11;
        this.endTime = j12;
        this.type = i11;
        this.fileId = fileId;
    }

    public static /* synthetic */ SnapshotPlaybackItem copy$default(SnapshotPlaybackItem snapshotPlaybackItem, long j11, long j12, int i11, String str, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            j11 = snapshotPlaybackItem.startTime;
        }
        long j13 = j11;
        if ((i12 & 2) != 0) {
            j12 = snapshotPlaybackItem.endTime;
        }
        long j14 = j12;
        if ((i12 & 4) != 0) {
            i11 = snapshotPlaybackItem.type;
        }
        int i13 = i11;
        if ((i12 & 8) != 0) {
            str = snapshotPlaybackItem.fileId;
        }
        return snapshotPlaybackItem.copy(j13, j14, i13, str);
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
    public final int getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getFileId() {
        return this.fileId;
    }

    public final SnapshotPlaybackItem copy(long startTime, long endTime, int type, String fileId) {
        j.h(fileId, "fileId");
        return new SnapshotPlaybackItem(startTime, endTime, type, fileId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SnapshotPlaybackItem)) {
            return false;
        }
        SnapshotPlaybackItem snapshotPlaybackItem = (SnapshotPlaybackItem) other;
        return this.startTime == snapshotPlaybackItem.startTime && this.endTime == snapshotPlaybackItem.endTime && this.type == snapshotPlaybackItem.type && j.c(this.fileId, snapshotPlaybackItem.fileId);
    }

    public final long getEndTime() {
        return this.endTime;
    }

    public final String getFileId() {
        return this.fileId;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        return (((((Long.hashCode(this.startTime) * 31) + Long.hashCode(this.endTime)) * 31) + Integer.hashCode(this.type)) * 31) + this.fileId.hashCode();
    }

    public String toString() {
        return "SnapshotPlaybackItem(startTime=" + this.startTime + ", endTime=" + this.endTime + ", type=" + this.type + ", fileId=" + this.fileId + ')';
    }

    public /* synthetic */ SnapshotPlaybackItem(long j11, long j12, int i11, String str, int i12, f fVar) {
        this(j11, j12, i11, (i12 & 8) != 0 ? "" : str);
    }

    public SnapshotPlaybackItem(long j11, long j12, int i11) {
        this(j11, j12, i11, String.valueOf(j11));
    }
}
