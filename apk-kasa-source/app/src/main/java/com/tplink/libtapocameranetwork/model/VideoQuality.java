package com.tplink.libtapocameranetwork.model;

import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003JS\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fJ\t\u0010 \u001a\u00020!HÖ\u0001J\u0006\u0010\"\u001a\u00020\u001cJ\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006$"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/VideoQuality;", "", "resolution", "", "bitRateType", "streamType", "quality", "bitRate", "frameRate", "hdr", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBitRate", "()Ljava/lang/String;", "getBitRateType", "getFrameRate", "getHdr", "getQuality", "getResolution", "getStreamType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "getResolutionType", "Lcom/tplink/libtapocameranetwork/model/ResolutionType;", "hashCode", "", "isHDROn", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class VideoQuality {
    private final String bitRate;

    @z3.c("bitrate_type")
    private final String bitRateType;

    @z3.c("frame_rate")
    private final String frameRate;
    private final String hdr;
    private final String quality;
    private final String resolution;

    @z3.c("stream_type")
    private final String streamType;

    public VideoQuality(String resolution, String bitRateType, String streamType, String quality, String bitRate, String str, String str2) {
        j.h(resolution, "resolution");
        j.h(bitRateType, "bitRateType");
        j.h(streamType, "streamType");
        j.h(quality, "quality");
        j.h(bitRate, "bitRate");
        this.resolution = resolution;
        this.bitRateType = bitRateType;
        this.streamType = streamType;
        this.quality = quality;
        this.bitRate = bitRate;
        this.frameRate = str;
        this.hdr = str2;
    }

    public static /* synthetic */ VideoQuality copy$default(VideoQuality videoQuality, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = videoQuality.resolution;
        }
        if ((i11 & 2) != 0) {
            str2 = videoQuality.bitRateType;
        }
        String str8 = str2;
        if ((i11 & 4) != 0) {
            str3 = videoQuality.streamType;
        }
        String str9 = str3;
        if ((i11 & 8) != 0) {
            str4 = videoQuality.quality;
        }
        String str10 = str4;
        if ((i11 & 16) != 0) {
            str5 = videoQuality.bitRate;
        }
        String str11 = str5;
        if ((i11 & 32) != 0) {
            str6 = videoQuality.frameRate;
        }
        String str12 = str6;
        if ((i11 & 64) != 0) {
            str7 = videoQuality.hdr;
        }
        return videoQuality.copy(str, str8, str9, str10, str11, str12, str7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getResolution() {
        return this.resolution;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBitRateType() {
        return this.bitRateType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getStreamType() {
        return this.streamType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getQuality() {
        return this.quality;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getBitRate() {
        return this.bitRate;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getFrameRate() {
        return this.frameRate;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getHdr() {
        return this.hdr;
    }

    public final VideoQuality copy(String resolution, String bitRateType, String streamType, String quality, String bitRate, String frameRate, String hdr) {
        j.h(resolution, "resolution");
        j.h(bitRateType, "bitRateType");
        j.h(streamType, "streamType");
        j.h(quality, "quality");
        j.h(bitRate, "bitRate");
        return new VideoQuality(resolution, bitRateType, streamType, quality, bitRate, frameRate, hdr);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VideoQuality)) {
            return false;
        }
        VideoQuality videoQuality = (VideoQuality) other;
        return j.c(this.resolution, videoQuality.resolution) && j.c(this.bitRateType, videoQuality.bitRateType) && j.c(this.streamType, videoQuality.streamType) && j.c(this.quality, videoQuality.quality) && j.c(this.bitRate, videoQuality.bitRate) && j.c(this.frameRate, videoQuality.frameRate) && j.c(this.hdr, videoQuality.hdr);
    }

    public final String getBitRate() {
        return this.bitRate;
    }

    public final String getBitRateType() {
        return this.bitRateType;
    }

    public final String getFrameRate() {
        return this.frameRate;
    }

    public final String getHdr() {
        return this.hdr;
    }

    public final String getQuality() {
        return this.quality;
    }

    public final String getResolution() {
        return this.resolution;
    }

    public final ResolutionType getResolutionType() {
        return ResolutionType.INSTANCE.fromString(this.resolution);
    }

    public final String getStreamType() {
        return this.streamType;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.resolution.hashCode() * 31) + this.bitRateType.hashCode()) * 31) + this.streamType.hashCode()) * 31) + this.quality.hashCode()) * 31) + this.bitRate.hashCode()) * 31;
        String str = this.frameRate;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.hdr;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final boolean isHDROn() {
        return j.c("1", this.hdr);
    }

    public String toString() {
        return "VideoQuality(resolution=" + this.resolution + ", bitRateType=" + this.bitRateType + ", streamType=" + this.streamType + ", quality=" + this.quality + ", bitRate=" + this.bitRate + ", frameRate=" + this.frameRate + ", hdr=" + this.hdr + ')';
    }
}
