package com.tplink.libtapoiotnetwork.bean.wifiswitch.result;

import com.tplink.libtpcommonstream.stream.control.common.PreviewAudio;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import com.tplinkra.iot.devices.camera.AbstractCamera;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: WiFiSwitchResult.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0019\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J0\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0011\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006 "}, d2 = {"Lcom/tplink/libtapoiotnetwork/bean/wifiswitch/result/OnOffState;", "", PreviewAudio.AUDIO_ENABLE, "", FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, "", "max_duration", "(Ljava/lang/Boolean;Ljava/lang/Integer;I)V", "getDuration", "()Ljava/lang/Integer;", "setDuration", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", AbstractCamera.getEnable, "()Ljava/lang/Boolean;", AbstractCamera.setEnable, "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getMax_duration", "()I", "setMax_duration", "(I)V", "component1", "component2", "component3", "copy", "(Ljava/lang/Boolean;Ljava/lang/Integer;I)Lcom/tplink/libtapoiotnetwork/bean/wifiswitch/result/OnOffState;", "equals", "other", "hashCode", "toString", "", "libtapoiotnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class OnOffState {
    private Integer duration;
    private Boolean enable;

    @c("max_duration")
    private int max_duration;

    public OnOffState(Boolean bool, Integer num, int i11) {
        this.enable = bool;
        this.duration = num;
        this.max_duration = i11;
    }

    public static /* synthetic */ OnOffState copy$default(OnOffState onOffState, Boolean bool, Integer num, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            bool = onOffState.enable;
        }
        if ((i12 & 2) != 0) {
            num = onOffState.duration;
        }
        if ((i12 & 4) != 0) {
            i11 = onOffState.max_duration;
        }
        return onOffState.copy(bool, num, i11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getEnable() {
        return this.enable;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getDuration() {
        return this.duration;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getMax_duration() {
        return this.max_duration;
    }

    public final OnOffState copy(Boolean enable, Integer duration, int max_duration) {
        return new OnOffState(enable, duration, max_duration);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OnOffState)) {
            return false;
        }
        OnOffState onOffState = (OnOffState) other;
        return j.c(this.enable, onOffState.enable) && j.c(this.duration, onOffState.duration) && this.max_duration == onOffState.max_duration;
    }

    public final Integer getDuration() {
        return this.duration;
    }

    public final Boolean getEnable() {
        return this.enable;
    }

    public final int getMax_duration() {
        return this.max_duration;
    }

    public int hashCode() {
        Boolean bool = this.enable;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Integer num = this.duration;
        return ((iHashCode + (num != null ? num.hashCode() : 0)) * 31) + Integer.hashCode(this.max_duration);
    }

    public final void setDuration(Integer num) {
        this.duration = num;
    }

    public final void setEnable(Boolean bool) {
        this.enable = bool;
    }

    public final void setMax_duration(int i11) {
        this.max_duration = i11;
    }

    public String toString() {
        return "OnOffState(enable=" + this.enable + ", duration=" + this.duration + ", max_duration=" + this.max_duration + ')';
    }

    public /* synthetic */ OnOffState(Boolean bool, Integer num, int i11, int i12, f fVar) {
        this(bool, num, (i12 & 4) != 0 ? 30 : i11);
    }
}
