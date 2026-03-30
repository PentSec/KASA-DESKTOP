package com.tplink.libtpnetwork.IoTNetwork.bean.trv;

import com.tplink.libtpcommonstream.stream.control.common.PreviewAudio;
import com.tplinkra.iot.devices.camera.AbstractCamera;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: NightModeInfo.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J&\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/NightModeInfo;", "", PreviewAudio.AUDIO_ENABLE, "", "effectiveTime", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/EffectiveTime;", "(Ljava/lang/Boolean;Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/EffectiveTime;)V", "getEffectiveTime", "()Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/EffectiveTime;", "setEffectiveTime", "(Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/EffectiveTime;)V", AbstractCamera.getEnable, "()Ljava/lang/Boolean;", AbstractCamera.setEnable, "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "component1", "component2", "copy", "(Ljava/lang/Boolean;Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/EffectiveTime;)Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/NightModeInfo;", "equals", "other", "hashCode", "", "toString", "", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class NightModeInfo {

    @c("effective_time")
    private EffectiveTime effectiveTime;

    @c(PreviewAudio.AUDIO_ENABLE)
    private Boolean enable;

    public NightModeInfo(Boolean bool, EffectiveTime effectiveTime) {
        this.enable = bool;
        this.effectiveTime = effectiveTime;
    }

    public static /* synthetic */ NightModeInfo copy$default(NightModeInfo nightModeInfo, Boolean bool, EffectiveTime effectiveTime, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            bool = nightModeInfo.enable;
        }
        if ((i11 & 2) != 0) {
            effectiveTime = nightModeInfo.effectiveTime;
        }
        return nightModeInfo.copy(bool, effectiveTime);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getEnable() {
        return this.enable;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final EffectiveTime getEffectiveTime() {
        return this.effectiveTime;
    }

    public final NightModeInfo copy(Boolean enable, EffectiveTime effectiveTime) {
        return new NightModeInfo(enable, effectiveTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!j.c(NightModeInfo.class, other != null ? other.getClass() : null)) {
            return false;
        }
        j.f(other, "null cannot be cast to non-null type com.tplink.libtpnetwork.IoTNetwork.bean.trv.NightModeInfo");
        NightModeInfo nightModeInfo = (NightModeInfo) other;
        return j.c(this.enable, nightModeInfo.enable) && j.c(this.effectiveTime, nightModeInfo.effectiveTime);
    }

    public final EffectiveTime getEffectiveTime() {
        return this.effectiveTime;
    }

    public final Boolean getEnable() {
        return this.enable;
    }

    public int hashCode() {
        Boolean bool = this.enable;
        int iHashCode = (bool != null ? bool.hashCode() : 0) * 31;
        EffectiveTime effectiveTime = this.effectiveTime;
        return iHashCode + (effectiveTime != null ? effectiveTime.hashCode() : 0);
    }

    public final void setEffectiveTime(EffectiveTime effectiveTime) {
        this.effectiveTime = effectiveTime;
    }

    public final void setEnable(Boolean bool) {
        this.enable = bool;
    }

    public String toString() {
        return "NightModeInfo(enable=" + this.enable + ", effectiveTime=" + this.effectiveTime + ')';
    }
}
