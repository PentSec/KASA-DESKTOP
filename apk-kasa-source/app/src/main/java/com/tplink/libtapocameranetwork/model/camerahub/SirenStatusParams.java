package com.tplink.libtapocameranetwork.model.camerahub;

import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: CameraHubModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\rJ<\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\nHÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR \u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0012\"\u0004\b\u0018\u0010\u0014¨\u0006$"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/camerahub/SirenStatusParams;", "", "status", "", "config", "Lcom/tplink/libtapocameranetwork/model/camerahub/SirenConfig;", "(Ljava/lang/String;Lcom/tplink/libtapocameranetwork/model/camerahub/SirenConfig;)V", "sirenType", "volume", FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "getDuration", "()Ljava/lang/Integer;", "setDuration", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getSirenType", "()Ljava/lang/String;", "setSirenType", "(Ljava/lang/String;)V", "getStatus", "setStatus", "getVolume", "setVolume", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/tplink/libtapocameranetwork/model/camerahub/SirenStatusParams;", "equals", "", "other", "hashCode", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class SirenStatusParams {
    private Integer duration;

    @c("siren_type")
    private String sirenType;
    private String status;
    private String volume;

    public SirenStatusParams(String status, String str, String str2, Integer num) {
        j.h(status, "status");
        this.status = status;
        this.sirenType = str;
        this.volume = str2;
        this.duration = num;
    }

    public static /* synthetic */ SirenStatusParams copy$default(SirenStatusParams sirenStatusParams, String str, String str2, String str3, Integer num, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = sirenStatusParams.status;
        }
        if ((i11 & 2) != 0) {
            str2 = sirenStatusParams.sirenType;
        }
        if ((i11 & 4) != 0) {
            str3 = sirenStatusParams.volume;
        }
        if ((i11 & 8) != 0) {
            num = sirenStatusParams.duration;
        }
        return sirenStatusParams.copy(str, str2, str3, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSirenType() {
        return this.sirenType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getVolume() {
        return this.volume;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getDuration() {
        return this.duration;
    }

    public final SirenStatusParams copy(String status, String sirenType, String volume, Integer duration) {
        j.h(status, "status");
        return new SirenStatusParams(status, sirenType, volume, duration);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SirenStatusParams)) {
            return false;
        }
        SirenStatusParams sirenStatusParams = (SirenStatusParams) other;
        return j.c(this.status, sirenStatusParams.status) && j.c(this.sirenType, sirenStatusParams.sirenType) && j.c(this.volume, sirenStatusParams.volume) && j.c(this.duration, sirenStatusParams.duration);
    }

    public final Integer getDuration() {
        return this.duration;
    }

    public final String getSirenType() {
        return this.sirenType;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getVolume() {
        return this.volume;
    }

    public int hashCode() {
        int iHashCode = this.status.hashCode() * 31;
        String str = this.sirenType;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.volume;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.duration;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public final void setDuration(Integer num) {
        this.duration = num;
    }

    public final void setSirenType(String str) {
        this.sirenType = str;
    }

    public final void setStatus(String str) {
        j.h(str, "<set-?>");
        this.status = str;
    }

    public final void setVolume(String str) {
        this.volume = str;
    }

    public String toString() {
        return "SirenStatusParams(status=" + this.status + ", sirenType=" + this.sirenType + ", volume=" + this.volume + ", duration=" + this.duration + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SirenStatusParams(String status, SirenConfig sirenConfig) {
        this(status, sirenConfig != null ? sirenConfig.getSirenType() : null, sirenConfig != null ? sirenConfig.getVolume() : null, sirenConfig != null ? Integer.valueOf(sirenConfig.getDuration()) : null);
        j.h(status, "status");
    }
}
