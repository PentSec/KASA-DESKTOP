package com.tplink.libtapocameranetwork.model;

import com.tplink.libtpcommonstream.stream.control.common.PreviewAudio;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.camera.AbstractCamera;
import com.tplinkra.iot.devices.router.AbstractRouter;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: SettingsCacheModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/RebootInfoCache;", "", PreviewAudio.AUDIO_ENABLE, "Lcom/tplink/libtapocameranetwork/model/OptionSwitch;", "time", "", "(Lcom/tplink/libtapocameranetwork/model/OptionSwitch;Ljava/lang/String;)V", AbstractCamera.getEnable, "()Lcom/tplink/libtapocameranetwork/model/OptionSwitch;", AbstractCamera.setEnable, "(Lcom/tplink/libtapocameranetwork/model/OptionSwitch;)V", AbstractSmartDevice.getTime, "()Ljava/lang/String;", AbstractRouter.setTime, "(Ljava/lang/String;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class RebootInfoCache {
    private OptionSwitch enable;
    private String time;

    public RebootInfoCache(OptionSwitch optionSwitch, String str) {
        this.enable = optionSwitch;
        this.time = str;
    }

    public static /* synthetic */ RebootInfoCache copy$default(RebootInfoCache rebootInfoCache, OptionSwitch optionSwitch, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            optionSwitch = rebootInfoCache.enable;
        }
        if ((i11 & 2) != 0) {
            str = rebootInfoCache.time;
        }
        return rebootInfoCache.copy(optionSwitch, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OptionSwitch getEnable() {
        return this.enable;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTime() {
        return this.time;
    }

    public final RebootInfoCache copy(OptionSwitch enable, String time) {
        return new RebootInfoCache(enable, time);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RebootInfoCache)) {
            return false;
        }
        RebootInfoCache rebootInfoCache = (RebootInfoCache) other;
        return this.enable == rebootInfoCache.enable && j.c(this.time, rebootInfoCache.time);
    }

    public final OptionSwitch getEnable() {
        return this.enable;
    }

    public final String getTime() {
        return this.time;
    }

    public int hashCode() {
        OptionSwitch optionSwitch = this.enable;
        int iHashCode = (optionSwitch == null ? 0 : optionSwitch.hashCode()) * 31;
        String str = this.time;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final void setEnable(OptionSwitch optionSwitch) {
        this.enable = optionSwitch;
    }

    public final void setTime(String str) {
        this.time = str;
    }

    public String toString() {
        return "RebootInfoCache(enable=" + this.enable + ", time=" + this.time + ')';
    }
}
