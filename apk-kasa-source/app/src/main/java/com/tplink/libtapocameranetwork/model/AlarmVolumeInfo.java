package com.tplink.libtapocameranetwork.model;

import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\bJ&\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/AlarmVolumeInfo;", "", "volume", "", FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, "", "(Ljava/lang/String;Ljava/lang/Integer;)V", "getDuration", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getVolume", "()Ljava/lang/String;", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/lang/Integer;)Lcom/tplink/libtapocameranetwork/model/AlarmVolumeInfo;", "equals", "", "other", "hashCode", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class AlarmVolumeInfo {

    @z3.c("alarm_duration")
    private final Integer duration;

    @z3.c("alarm_volume")
    private final String volume;

    public AlarmVolumeInfo(String str, Integer num) {
        this.volume = str;
        this.duration = num;
    }

    public static /* synthetic */ AlarmVolumeInfo copy$default(AlarmVolumeInfo alarmVolumeInfo, String str, Integer num, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = alarmVolumeInfo.volume;
        }
        if ((i11 & 2) != 0) {
            num = alarmVolumeInfo.duration;
        }
        return alarmVolumeInfo.copy(str, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVolume() {
        return this.volume;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getDuration() {
        return this.duration;
    }

    public final AlarmVolumeInfo copy(String volume, Integer duration) {
        return new AlarmVolumeInfo(volume, duration);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AlarmVolumeInfo)) {
            return false;
        }
        AlarmVolumeInfo alarmVolumeInfo = (AlarmVolumeInfo) other;
        return j.c(this.volume, alarmVolumeInfo.volume) && j.c(this.duration, alarmVolumeInfo.duration);
    }

    public final Integer getDuration() {
        return this.duration;
    }

    public final String getVolume() {
        return this.volume;
    }

    public int hashCode() {
        String str = this.volume;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.duration;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "AlarmVolumeInfo(volume=" + this.volume + ", duration=" + this.duration + ')';
    }
}
