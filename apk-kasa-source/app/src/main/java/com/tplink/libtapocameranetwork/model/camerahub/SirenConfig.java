package com.tplink.libtapocameranetwork.model.camerahub;

import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: CameraHubModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J'\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/camerahub/SirenConfig;", "", "sirenType", "", "volume", FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, "", "(Ljava/lang/String;Ljava/lang/String;I)V", "getDuration", "()I", "setDuration", "(I)V", "getSirenType", "()Ljava/lang/String;", "setSirenType", "(Ljava/lang/String;)V", "getVolume", "setVolume", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "Companion", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class SirenConfig {
    public static final int DEFAULT_DURATION_IN_SEC = 300;
    private int duration;

    @c("siren_type")
    private String sirenType;
    private String volume;

    public SirenConfig(String sirenType, String volume, int i11) {
        j.h(sirenType, "sirenType");
        j.h(volume, "volume");
        this.sirenType = sirenType;
        this.volume = volume;
        this.duration = i11;
    }

    public static /* synthetic */ SirenConfig copy$default(SirenConfig sirenConfig, String str, String str2, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = sirenConfig.sirenType;
        }
        if ((i12 & 2) != 0) {
            str2 = sirenConfig.volume;
        }
        if ((i12 & 4) != 0) {
            i11 = sirenConfig.duration;
        }
        return sirenConfig.copy(str, str2, i11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSirenType() {
        return this.sirenType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getVolume() {
        return this.volume;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getDuration() {
        return this.duration;
    }

    public final SirenConfig copy(String sirenType, String volume, int duration) {
        j.h(sirenType, "sirenType");
        j.h(volume, "volume");
        return new SirenConfig(sirenType, volume, duration);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SirenConfig)) {
            return false;
        }
        SirenConfig sirenConfig = (SirenConfig) other;
        return j.c(this.sirenType, sirenConfig.sirenType) && j.c(this.volume, sirenConfig.volume) && this.duration == sirenConfig.duration;
    }

    public final int getDuration() {
        return this.duration;
    }

    public final String getSirenType() {
        return this.sirenType;
    }

    public final String getVolume() {
        return this.volume;
    }

    public int hashCode() {
        return (((this.sirenType.hashCode() * 31) + this.volume.hashCode()) * 31) + Integer.hashCode(this.duration);
    }

    public final void setDuration(int i11) {
        this.duration = i11;
    }

    public final void setSirenType(String str) {
        j.h(str, "<set-?>");
        this.sirenType = str;
    }

    public final void setVolume(String str) {
        j.h(str, "<set-?>");
        this.volume = str;
    }

    public String toString() {
        return "SirenConfig(sirenType=" + this.sirenType + ", volume=" + this.volume + ", duration=" + this.duration + ')';
    }
}
