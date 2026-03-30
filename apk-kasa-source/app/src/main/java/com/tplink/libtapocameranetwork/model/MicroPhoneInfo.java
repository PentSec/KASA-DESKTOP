package com.tplink.libtapocameranetwork.model;

import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\bJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003JC\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\n\"\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/MicroPhoneInfo;", "", "volume", "", "channels", FFmpegMediaMetadataRetriever.METADATA_KEY_VARIANT_BITRATE, "encodeType", "samplingRate", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBitrate", "()Ljava/lang/String;", "getChannels", "getEncodeType", "getSamplingRate", "getVolume", "setVolume", "(Ljava/lang/String;)V", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class MicroPhoneInfo {
    private final String bitrate;
    private final String channels;

    @z3.c("encode_type")
    private final String encodeType;

    @z3.c("sampling_rate")
    private final String samplingRate;
    private String volume;

    public MicroPhoneInfo(String volume, String str, String str2, String str3, String str4) {
        j.h(volume, "volume");
        this.volume = volume;
        this.channels = str;
        this.bitrate = str2;
        this.encodeType = str3;
        this.samplingRate = str4;
    }

    public static /* synthetic */ MicroPhoneInfo copy$default(MicroPhoneInfo microPhoneInfo, String str, String str2, String str3, String str4, String str5, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = microPhoneInfo.volume;
        }
        if ((i11 & 2) != 0) {
            str2 = microPhoneInfo.channels;
        }
        String str6 = str2;
        if ((i11 & 4) != 0) {
            str3 = microPhoneInfo.bitrate;
        }
        String str7 = str3;
        if ((i11 & 8) != 0) {
            str4 = microPhoneInfo.encodeType;
        }
        String str8 = str4;
        if ((i11 & 16) != 0) {
            str5 = microPhoneInfo.samplingRate;
        }
        return microPhoneInfo.copy(str, str6, str7, str8, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVolume() {
        return this.volume;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getChannels() {
        return this.channels;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBitrate() {
        return this.bitrate;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getEncodeType() {
        return this.encodeType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSamplingRate() {
        return this.samplingRate;
    }

    public final MicroPhoneInfo copy(String volume, String channels, String bitrate, String encodeType, String samplingRate) {
        j.h(volume, "volume");
        return new MicroPhoneInfo(volume, channels, bitrate, encodeType, samplingRate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MicroPhoneInfo)) {
            return false;
        }
        MicroPhoneInfo microPhoneInfo = (MicroPhoneInfo) other;
        return j.c(this.volume, microPhoneInfo.volume) && j.c(this.channels, microPhoneInfo.channels) && j.c(this.bitrate, microPhoneInfo.bitrate) && j.c(this.encodeType, microPhoneInfo.encodeType) && j.c(this.samplingRate, microPhoneInfo.samplingRate);
    }

    public final String getBitrate() {
        return this.bitrate;
    }

    public final String getChannels() {
        return this.channels;
    }

    public final String getEncodeType() {
        return this.encodeType;
    }

    public final String getSamplingRate() {
        return this.samplingRate;
    }

    public final String getVolume() {
        return this.volume;
    }

    public int hashCode() {
        int iHashCode = this.volume.hashCode() * 31;
        String str = this.channels;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.bitrate;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.encodeType;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.samplingRate;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final void setVolume(String str) {
        j.h(str, "<set-?>");
        this.volume = str;
    }

    public String toString() {
        return "MicroPhoneInfo(volume=" + this.volume + ", channels=" + this.channels + ", bitrate=" + this.bitrate + ", encodeType=" + this.encodeType + ", samplingRate=" + this.samplingRate + ')';
    }
}
