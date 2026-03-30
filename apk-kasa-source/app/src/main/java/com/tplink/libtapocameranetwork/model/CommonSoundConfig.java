package com.tplink.libtapocameranetwork.model;

import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: DoorBellModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u001a\u0010\u001bB\u001d\b\u0016\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u001a\u0010\u001cJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0006\u001a\u00020\u0002J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0007HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\t\u0010\r\u001a\u00020\u0007HÖ\u0001J\t\u0010\u000f\u001a\u00020\u000eHÖ\u0001J\u0013\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003R$\u0010\n\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0013\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\u0017¨\u0006\u001d"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/CommonSoundConfig;", "", "Lcom/tplink/libtapocameranetwork/model/DoorbellRingType;", "type", "Lpf0/j;", "setType", "getType", "", "component1", "component2", "volume", "ringType", "copy", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "getVolume", "()Ljava/lang/String;", "setVolume", "(Ljava/lang/String;)V", "getRingType", "setRingType", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "(Ljava/lang/Integer;Ljava/lang/String;)V", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class CommonSoundConfig {

    @z3.c("ring_type")
    private String ringType;

    @z3.c("volume")
    private String volume;

    public CommonSoundConfig(String str, String str2) {
        this.volume = str;
        this.ringType = str2;
    }

    public static /* synthetic */ CommonSoundConfig copy$default(CommonSoundConfig commonSoundConfig, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = commonSoundConfig.volume;
        }
        if ((i11 & 2) != 0) {
            str2 = commonSoundConfig.ringType;
        }
        return commonSoundConfig.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVolume() {
        return this.volume;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRingType() {
        return this.ringType;
    }

    public final CommonSoundConfig copy(String volume, String ringType) {
        return new CommonSoundConfig(volume, ringType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CommonSoundConfig)) {
            return false;
        }
        CommonSoundConfig commonSoundConfig = (CommonSoundConfig) other;
        return j.c(this.volume, commonSoundConfig.volume) && j.c(this.ringType, commonSoundConfig.ringType);
    }

    public final String getRingType() {
        return this.ringType;
    }

    public final DoorbellRingType getType() {
        for (DoorbellRingType doorbellRingType : DoorbellRingType.values()) {
            if (j.c(doorbellRingType.getValue(), this.ringType)) {
                return doorbellRingType;
            }
        }
        return DoorbellRingType.SIREN;
    }

    public final String getVolume() {
        return this.volume;
    }

    public int hashCode() {
        String str = this.volume;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.ringType;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setRingType(String str) {
        this.ringType = str;
    }

    public final void setType(DoorbellRingType type) {
        j.h(type, "type");
        this.ringType = type.getValue();
    }

    public final void setVolume(String str) {
        this.volume = str;
    }

    public String toString() {
        return "CommonSoundConfig(volume=" + this.volume + ", ringType=" + this.ringType + ')';
    }

    public CommonSoundConfig(Integer num, String str) {
        this(String.valueOf(num), str);
    }
}
