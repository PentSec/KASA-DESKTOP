package com.tplink.libtpnetwork.robotnetwork.datamodel;

import kotlin.Metadata;
import kotlin.jvm.internal.f;
import z3.c;

/* JADX INFO: compiled from: DataModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/VoiceDownloadState;", "", "downloadProgress", "", "status", "(II)V", "getDownloadProgress", "()I", "setDownloadProgress", "(I)V", "getStatus", "setStatus", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "Companion", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class VoiceDownloadState {
    public static final int STATE_DOWNLOADED = 3;
    public static final int STATE_DOWNLOADING = 2;
    public static final int STATE_DOWNLOAD_FAIL = 4;
    public static final int STATE_IDLE = 0;
    public static final int STATE_OTHER_FAIL = 5;
    public static final int STATE_PREPARING = 1;

    @c("download_progress")
    private int downloadProgress;
    private int status;

    /* JADX WARN: Illegal instructions before constructor call */
    public VoiceDownloadState() {
        int i11 = 0;
        this(i11, i11, 3, null);
    }

    public static /* synthetic */ VoiceDownloadState copy$default(VoiceDownloadState voiceDownloadState, int i11, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = voiceDownloadState.downloadProgress;
        }
        if ((i13 & 2) != 0) {
            i12 = voiceDownloadState.status;
        }
        return voiceDownloadState.copy(i11, i12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getDownloadProgress() {
        return this.downloadProgress;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    public final VoiceDownloadState copy(int downloadProgress, int status) {
        return new VoiceDownloadState(downloadProgress, status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VoiceDownloadState)) {
            return false;
        }
        VoiceDownloadState voiceDownloadState = (VoiceDownloadState) other;
        return this.downloadProgress == voiceDownloadState.downloadProgress && this.status == voiceDownloadState.status;
    }

    public final int getDownloadProgress() {
        return this.downloadProgress;
    }

    public final int getStatus() {
        return this.status;
    }

    public int hashCode() {
        return (Integer.hashCode(this.downloadProgress) * 31) + Integer.hashCode(this.status);
    }

    public final void setDownloadProgress(int i11) {
        this.downloadProgress = i11;
    }

    public final void setStatus(int i11) {
        this.status = i11;
    }

    public String toString() {
        return "VoiceDownloadState(downloadProgress=" + this.downloadProgress + ", status=" + this.status + ')';
    }

    public VoiceDownloadState(int i11, int i12) {
        this.downloadProgress = i11;
        this.status = i12;
    }

    public /* synthetic */ VoiceDownloadState(int i11, int i12, int i13, f fVar) {
        this((i13 & 1) != 0 ? 0 : i11, (i13 & 2) != 0 ? 0 : i12);
    }
}
