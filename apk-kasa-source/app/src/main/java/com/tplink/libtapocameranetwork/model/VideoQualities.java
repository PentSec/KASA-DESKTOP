package com.tplink.libtapocameranetwork.model;

import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: ModelAdapter.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\bJ\u000b\u0010\f\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0006HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/VideoQualities;", "", "wrappers", "Lcom/tplink/libtapocameranetwork/model/Wrappers;", "(Lcom/tplink/libtapocameranetwork/model/Wrappers;)V", "main", "Lcom/tplink/libtapocameranetwork/model/VideoQuality;", "minor", "(Lcom/tplink/libtapocameranetwork/model/VideoQuality;Lcom/tplink/libtapocameranetwork/model/VideoQuality;)V", "getMain", "()Lcom/tplink/libtapocameranetwork/model/VideoQuality;", "getMinor", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class VideoQualities {
    private final VideoQuality main;
    private final VideoQuality minor;

    public VideoQualities(VideoQuality videoQuality, VideoQuality videoQuality2) {
        this.main = videoQuality;
        this.minor = videoQuality2;
    }

    public static /* synthetic */ VideoQualities copy$default(VideoQualities videoQualities, VideoQuality videoQuality, VideoQuality videoQuality2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            videoQuality = videoQualities.main;
        }
        if ((i11 & 2) != 0) {
            videoQuality2 = videoQualities.minor;
        }
        return videoQualities.copy(videoQuality, videoQuality2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final VideoQuality getMain() {
        return this.main;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final VideoQuality getMinor() {
        return this.minor;
    }

    public final VideoQualities copy(VideoQuality main, VideoQuality minor) {
        return new VideoQualities(main, minor);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VideoQualities)) {
            return false;
        }
        VideoQualities videoQualities = (VideoQualities) other;
        return j.c(this.main, videoQualities.main) && j.c(this.minor, videoQualities.minor);
    }

    public final VideoQuality getMain() {
        return this.main;
    }

    public final VideoQuality getMinor() {
        return this.minor;
    }

    public int hashCode() {
        VideoQuality videoQuality = this.main;
        int iHashCode = (videoQuality == null ? 0 : videoQuality.hashCode()) * 31;
        VideoQuality videoQuality2 = this.minor;
        return iHashCode + (videoQuality2 != null ? videoQuality2.hashCode() : 0);
    }

    public String toString() {
        return "VideoQualities(main=" + this.main + ", minor=" + this.minor + ')';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public VideoQualities(Wrappers wrappers) {
        j.h(wrappers, "wrappers");
        Module module = Module.VIDEO;
        this((VideoQuality) Model.typeCastJson(wrappers, module, Section.VIDEO_MAIN, VideoQuality.class), (VideoQuality) Model.typeCastJson(wrappers, module, Section.VIDEO_MINOR, VideoQuality.class));
    }
}
