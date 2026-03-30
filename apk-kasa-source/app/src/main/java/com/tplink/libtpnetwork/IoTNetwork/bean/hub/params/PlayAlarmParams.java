package com.tplink.libtpnetwork.IoTNetwork.bean.hub.params;

import kotlin.Metadata;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: PlayAlarmParams.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J'\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/hub/params/PlayAlarmParams;", "", "alarmType", "", "alarmVolume", "alarmDuration", "", "(Ljava/lang/String;Ljava/lang/String;I)V", "getAlarmDuration", "()I", "setAlarmDuration", "(I)V", "getAlarmType", "()Ljava/lang/String;", "setAlarmType", "(Ljava/lang/String;)V", "getAlarmVolume", "setAlarmVolume", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class PlayAlarmParams {

    @c("alarm_duration")
    private int alarmDuration;

    @c("alarm_type")
    private String alarmType;

    @c("alarm_volume")
    private String alarmVolume;

    public PlayAlarmParams(String alarmType, String alarmVolume, int i11) {
        j.h(alarmType, "alarmType");
        j.h(alarmVolume, "alarmVolume");
        this.alarmType = alarmType;
        this.alarmVolume = alarmVolume;
        this.alarmDuration = i11;
    }

    public static /* synthetic */ PlayAlarmParams copy$default(PlayAlarmParams playAlarmParams, String str, String str2, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = playAlarmParams.alarmType;
        }
        if ((i12 & 2) != 0) {
            str2 = playAlarmParams.alarmVolume;
        }
        if ((i12 & 4) != 0) {
            i11 = playAlarmParams.alarmDuration;
        }
        return playAlarmParams.copy(str, str2, i11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAlarmType() {
        return this.alarmType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAlarmVolume() {
        return this.alarmVolume;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getAlarmDuration() {
        return this.alarmDuration;
    }

    public final PlayAlarmParams copy(String alarmType, String alarmVolume, int alarmDuration) {
        j.h(alarmType, "alarmType");
        j.h(alarmVolume, "alarmVolume");
        return new PlayAlarmParams(alarmType, alarmVolume, alarmDuration);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlayAlarmParams)) {
            return false;
        }
        PlayAlarmParams playAlarmParams = (PlayAlarmParams) other;
        return j.c(this.alarmType, playAlarmParams.alarmType) && j.c(this.alarmVolume, playAlarmParams.alarmVolume) && this.alarmDuration == playAlarmParams.alarmDuration;
    }

    public final int getAlarmDuration() {
        return this.alarmDuration;
    }

    public final String getAlarmType() {
        return this.alarmType;
    }

    public final String getAlarmVolume() {
        return this.alarmVolume;
    }

    public int hashCode() {
        return (((this.alarmType.hashCode() * 31) + this.alarmVolume.hashCode()) * 31) + Integer.hashCode(this.alarmDuration);
    }

    public final void setAlarmDuration(int i11) {
        this.alarmDuration = i11;
    }

    public final void setAlarmType(String str) {
        j.h(str, "<set-?>");
        this.alarmType = str;
    }

    public final void setAlarmVolume(String str) {
        j.h(str, "<set-?>");
        this.alarmVolume = str;
    }

    public String toString() {
        return "PlayAlarmParams(alarmType=" + this.alarmType + ", alarmVolume=" + this.alarmVolume + ", alarmDuration=" + this.alarmDuration + ')';
    }
}
