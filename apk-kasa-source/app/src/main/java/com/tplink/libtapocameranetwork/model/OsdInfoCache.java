package com.tplink.libtapocameranetwork.model;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.tplink.libtpcommonstream.stream.control.common.PreviewAudio;
import com.tplinkra.iot.devices.camera.AbstractCamera;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: SettingsCacheModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\bJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\n\"\u0004\b\u0014\u0010\f¨\u0006 "}, d2 = {"Lcom/tplink/libtapocameranetwork/model/OsdInfoCache;", "", PreviewAudio.AUDIO_ENABLE, "Lcom/tplink/libtapocameranetwork/model/OptionSwitch;", AppMeasurementSdk.ConditionalUserProperty.NAME, "", "textEnable", "logoEnable", "(Lcom/tplink/libtapocameranetwork/model/OptionSwitch;Ljava/lang/String;Lcom/tplink/libtapocameranetwork/model/OptionSwitch;Lcom/tplink/libtapocameranetwork/model/OptionSwitch;)V", AbstractCamera.getEnable, "()Lcom/tplink/libtapocameranetwork/model/OptionSwitch;", AbstractCamera.setEnable, "(Lcom/tplink/libtapocameranetwork/model/OptionSwitch;)V", "getLogoEnable", "setLogoEnable", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "getTextEnable", "setTextEnable", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class OsdInfoCache {
    private OptionSwitch enable;
    private OptionSwitch logoEnable;
    private String name;
    private OptionSwitch textEnable;

    public OsdInfoCache(OptionSwitch optionSwitch, String str, OptionSwitch optionSwitch2, OptionSwitch optionSwitch3) {
        this.enable = optionSwitch;
        this.name = str;
        this.textEnable = optionSwitch2;
        this.logoEnable = optionSwitch3;
    }

    public static /* synthetic */ OsdInfoCache copy$default(OsdInfoCache osdInfoCache, OptionSwitch optionSwitch, String str, OptionSwitch optionSwitch2, OptionSwitch optionSwitch3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            optionSwitch = osdInfoCache.enable;
        }
        if ((i11 & 2) != 0) {
            str = osdInfoCache.name;
        }
        if ((i11 & 4) != 0) {
            optionSwitch2 = osdInfoCache.textEnable;
        }
        if ((i11 & 8) != 0) {
            optionSwitch3 = osdInfoCache.logoEnable;
        }
        return osdInfoCache.copy(optionSwitch, str, optionSwitch2, optionSwitch3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OptionSwitch getEnable() {
        return this.enable;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final OptionSwitch getTextEnable() {
        return this.textEnable;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final OptionSwitch getLogoEnable() {
        return this.logoEnable;
    }

    public final OsdInfoCache copy(OptionSwitch enable, String name, OptionSwitch textEnable, OptionSwitch logoEnable) {
        return new OsdInfoCache(enable, name, textEnable, logoEnable);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OsdInfoCache)) {
            return false;
        }
        OsdInfoCache osdInfoCache = (OsdInfoCache) other;
        return this.enable == osdInfoCache.enable && j.c(this.name, osdInfoCache.name) && this.textEnable == osdInfoCache.textEnable && this.logoEnable == osdInfoCache.logoEnable;
    }

    public final OptionSwitch getEnable() {
        return this.enable;
    }

    public final OptionSwitch getLogoEnable() {
        return this.logoEnable;
    }

    public final String getName() {
        return this.name;
    }

    public final OptionSwitch getTextEnable() {
        return this.textEnable;
    }

    public int hashCode() {
        OptionSwitch optionSwitch = this.enable;
        int iHashCode = (optionSwitch == null ? 0 : optionSwitch.hashCode()) * 31;
        String str = this.name;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        OptionSwitch optionSwitch2 = this.textEnable;
        int iHashCode3 = (iHashCode2 + (optionSwitch2 == null ? 0 : optionSwitch2.hashCode())) * 31;
        OptionSwitch optionSwitch3 = this.logoEnable;
        return iHashCode3 + (optionSwitch3 != null ? optionSwitch3.hashCode() : 0);
    }

    public final void setEnable(OptionSwitch optionSwitch) {
        this.enable = optionSwitch;
    }

    public final void setLogoEnable(OptionSwitch optionSwitch) {
        this.logoEnable = optionSwitch;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setTextEnable(OptionSwitch optionSwitch) {
        this.textEnable = optionSwitch;
    }

    public String toString() {
        return "OsdInfoCache(enable=" + this.enable + ", name=" + this.name + ", textEnable=" + this.textEnable + ", logoEnable=" + this.logoEnable + ')';
    }
}
