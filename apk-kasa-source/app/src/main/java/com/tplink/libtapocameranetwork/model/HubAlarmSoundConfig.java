package com.tplink.libtapocameranetwork.model;

import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006B\u0019\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR \u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/HubAlarmSoundConfig;", "", "volume", "", "sirenType", "", "(Ljava/lang/Integer;Ljava/lang/String;)V", "sirenVolume", "(Ljava/lang/String;Ljava/lang/String;)V", "getSirenType", "()Ljava/lang/String;", "setSirenType", "(Ljava/lang/String;)V", "getSirenVolume", "setSirenVolume", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class HubAlarmSoundConfig {

    @z3.c("siren_type")
    private String sirenType;

    @z3.c("siren_volume")
    private String sirenVolume;

    public HubAlarmSoundConfig(String str, String str2) {
        this.sirenVolume = str;
        this.sirenType = str2;
    }

    public static /* synthetic */ HubAlarmSoundConfig copy$default(HubAlarmSoundConfig hubAlarmSoundConfig, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = hubAlarmSoundConfig.sirenVolume;
        }
        if ((i11 & 2) != 0) {
            str2 = hubAlarmSoundConfig.sirenType;
        }
        return hubAlarmSoundConfig.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSirenVolume() {
        return this.sirenVolume;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSirenType() {
        return this.sirenType;
    }

    public final HubAlarmSoundConfig copy(String sirenVolume, String sirenType) {
        return new HubAlarmSoundConfig(sirenVolume, sirenType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HubAlarmSoundConfig)) {
            return false;
        }
        HubAlarmSoundConfig hubAlarmSoundConfig = (HubAlarmSoundConfig) other;
        return j.c(this.sirenVolume, hubAlarmSoundConfig.sirenVolume) && j.c(this.sirenType, hubAlarmSoundConfig.sirenType);
    }

    public final String getSirenType() {
        return this.sirenType;
    }

    public final String getSirenVolume() {
        return this.sirenVolume;
    }

    public int hashCode() {
        String str = this.sirenVolume;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.sirenType;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setSirenType(String str) {
        this.sirenType = str;
    }

    public final void setSirenVolume(String str) {
        this.sirenVolume = str;
    }

    public String toString() {
        return "HubAlarmSoundConfig(sirenVolume=" + this.sirenVolume + ", sirenType=" + this.sirenType + ')';
    }

    public HubAlarmSoundConfig(Integer num, String str) {
        this(String.valueOf(num), str);
    }
}
