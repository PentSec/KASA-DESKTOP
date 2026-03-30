package com.tplink.libtpnetwork.IoTNetwork.bean.sub.result;

import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: SensorAlarmConfig.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\tJ0\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/result/SensorAlarmConfig;", "", "type", "", "volume", FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "getDuration", "()Ljava/lang/Integer;", "setDuration", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getType", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", "getVolume", "setVolume", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/result/SensorAlarmConfig;", "equals", "", "other", "hashCode", "toString", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class SensorAlarmConfig {
    private Integer duration;
    private String type;
    private String volume;

    public SensorAlarmConfig(String str, String volume, Integer num) {
        j.h(volume, "volume");
        this.type = str;
        this.volume = volume;
        this.duration = num;
    }

    public static /* synthetic */ SensorAlarmConfig copy$default(SensorAlarmConfig sensorAlarmConfig, String str, String str2, Integer num, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = sensorAlarmConfig.type;
        }
        if ((i11 & 2) != 0) {
            str2 = sensorAlarmConfig.volume;
        }
        if ((i11 & 4) != 0) {
            num = sensorAlarmConfig.duration;
        }
        return sensorAlarmConfig.copy(str, str2, num);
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
    public final Integer getDuration() {
        return this.duration;
    }

    public final SensorAlarmConfig copy(String type, String volume, Integer duration) {
        j.h(volume, "volume");
        return new SensorAlarmConfig(type, volume, duration);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SensorAlarmConfig)) {
            return false;
        }
        SensorAlarmConfig sensorAlarmConfig = (SensorAlarmConfig) other;
        return j.c(this.type, sensorAlarmConfig.type) && j.c(this.volume, sensorAlarmConfig.volume) && j.c(this.duration, sensorAlarmConfig.duration);
    }

    public final Integer getDuration() {
        return this.duration;
    }

    public final String getType() {
        return this.type;
    }

    public final String getVolume() {
        return this.volume;
    }

    public int hashCode() {
        String str = this.type;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.volume.hashCode()) * 31;
        Integer num = this.duration;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final void setDuration(Integer num) {
        this.duration = num;
    }

    public final void setType(String str) {
        this.type = str;
    }

    public final void setVolume(String str) {
        j.h(str, "<set-?>");
        this.volume = str;
    }

    public String toString() {
        return "SensorAlarmConfig(type=" + this.type + ", volume=" + this.volume + ", duration=" + this.duration + ')';
    }
}
