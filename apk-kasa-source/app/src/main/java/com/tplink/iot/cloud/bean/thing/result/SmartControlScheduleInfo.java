package com.tplink.iot.cloud.bean.thing.result;

import com.tplink.libtpcommonstream.stream.control.common.PreviewAudio;
import com.tplinkra.iot.devices.camera.AbstractCamera;
import com.tplinkra.iot.devices.smartplug.AbstractSmartPlug;
import io.netty.handler.codec.rtsp.RtspHeaders;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: SmartControlScheduleBeans.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J&\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000b\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/tplink/iot/cloud/bean/thing/result/SmartControlScheduleInfo;", "", PreviewAudio.AUDIO_ENABLE, "", RtspHeaders.Values.MODE, "", "(Ljava/lang/Boolean;Ljava/lang/String;)V", AbstractCamera.getEnable, "()Ljava/lang/Boolean;", AbstractCamera.setEnable, "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", AbstractSmartPlug.getMode, "()Ljava/lang/String;", AbstractSmartPlug.setMode, "(Ljava/lang/String;)V", "component1", "component2", "copy", "(Ljava/lang/Boolean;Ljava/lang/String;)Lcom/tplink/iot/cloud/bean/thing/result/SmartControlScheduleInfo;", "equals", "other", "hashCode", "", "toString", "Companion", "libtpiotcloud_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class SmartControlScheduleInfo {
    public static final String MODE_EVERYDAY = "everyday";
    public static final String MODE_SINGLE_DAY = "single_day";
    public static final String MODE_WEEKDAY_SAT_SUN = "weekday_sat_sun";
    private Boolean enable;
    private String mode;

    public SmartControlScheduleInfo(Boolean bool, String str) {
        this.enable = bool;
        this.mode = str;
    }

    public static /* synthetic */ SmartControlScheduleInfo copy$default(SmartControlScheduleInfo smartControlScheduleInfo, Boolean bool, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            bool = smartControlScheduleInfo.enable;
        }
        if ((i11 & 2) != 0) {
            str = smartControlScheduleInfo.mode;
        }
        return smartControlScheduleInfo.copy(bool, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getEnable() {
        return this.enable;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMode() {
        return this.mode;
    }

    public final SmartControlScheduleInfo copy(Boolean enable, String mode) {
        return new SmartControlScheduleInfo(enable, mode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SmartControlScheduleInfo)) {
            return false;
        }
        SmartControlScheduleInfo smartControlScheduleInfo = (SmartControlScheduleInfo) other;
        return j.c(this.enable, smartControlScheduleInfo.enable) && j.c(this.mode, smartControlScheduleInfo.mode);
    }

    public final Boolean getEnable() {
        return this.enable;
    }

    public final String getMode() {
        return this.mode;
    }

    public int hashCode() {
        Boolean bool = this.enable;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.mode;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final void setEnable(Boolean bool) {
        this.enable = bool;
    }

    public final void setMode(String str) {
        this.mode = str;
    }

    public String toString() {
        return "SmartControlScheduleInfo(enable=" + this.enable + ", mode=" + this.mode + ')';
    }
}
