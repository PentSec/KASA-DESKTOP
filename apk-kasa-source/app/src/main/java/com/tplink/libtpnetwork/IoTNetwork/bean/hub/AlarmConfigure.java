package com.tplink.libtpnetwork.IoTNetwork.bean.hub;

import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: AlarmConfigure.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J'\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/hub/AlarmConfigure;", "", "type", "", "volume", FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, "", "(Ljava/lang/String;Ljava/lang/String;I)V", "getDuration", "()I", "setDuration", "(I)V", "getType", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", "getVolume", "setVolume", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "Companion", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class AlarmConfigure {
    public static final int DEFAULT_DURATION_IN_SEC = 300;
    private int duration;
    private String type;
    private String volume;

    public AlarmConfigure(String type, String volume, int i11) {
        j.h(type, "type");
        j.h(volume, "volume");
        this.type = type;
        this.volume = volume;
        this.duration = i11;
    }

    public static /* synthetic */ AlarmConfigure copy$default(AlarmConfigure alarmConfigure, String str, String str2, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = alarmConfigure.type;
        }
        if ((i12 & 2) != 0) {
            str2 = alarmConfigure.volume;
        }
        if ((i12 & 4) != 0) {
            i11 = alarmConfigure.duration;
        }
        return alarmConfigure.copy(str, str2, i11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getVolume() {
        return this.volume;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getDuration() {
        return this.duration;
    }

    public final AlarmConfigure copy(String type, String volume, int duration) {
        j.h(type, "type");
        j.h(volume, "volume");
        return new AlarmConfigure(type, volume, duration);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AlarmConfigure)) {
            return false;
        }
        AlarmConfigure alarmConfigure = (AlarmConfigure) other;
        return j.c(this.type, alarmConfigure.type) && j.c(this.volume, alarmConfigure.volume) && this.duration == alarmConfigure.duration;
    }

    public final int getDuration() {
        return this.duration;
    }

    public final String getType() {
        return this.type;
    }

    public final String getVolume() {
        return this.volume;
    }

    public int hashCode() {
        return (((this.type.hashCode() * 31) + this.volume.hashCode()) * 31) + Integer.hashCode(this.duration);
    }

    public final void setDuration(int i11) {
        this.duration = i11;
    }

    public final void setType(String str) {
        j.h(str, "<set-?>");
        this.type = str;
    }

    public final void setVolume(String str) {
        j.h(str, "<set-?>");
        this.volume = str;
    }

    public String toString() {
        return "AlarmConfigure(type=" + this.type + ", volume=" + this.volume + ", duration=" + this.duration + ')';
    }
}
