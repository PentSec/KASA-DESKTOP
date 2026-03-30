package com.tplink.hellotp.features.lightingeffects.overview.colorpreset.model;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.devices.light.AbstractLight;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: ColorPreset.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/overview/colorpreset/model/ColorPreset;", "", FirebaseAnalytics.Param.INDEX, "", "lightState", "Lcom/tplinkra/iot/devices/common/LightState;", "(ILcom/tplinkra/iot/devices/common/LightState;)V", "getIndex", "()I", AbstractLight.getLightState, "()Lcom/tplinkra/iot/devices/common/LightState;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class ColorPreset {
    private final int index;
    private final LightState lightState;

    public ColorPreset(int i11, LightState lightState) {
        j.h(lightState, "lightState");
        this.index = i11;
        this.lightState = lightState;
    }

    public static /* synthetic */ ColorPreset copy$default(ColorPreset colorPreset, int i11, LightState lightState, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = colorPreset.index;
        }
        if ((i12 & 2) != 0) {
            lightState = colorPreset.lightState;
        }
        return colorPreset.copy(i11, lightState);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getIndex() {
        return this.index;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LightState getLightState() {
        return this.lightState;
    }

    public final ColorPreset copy(int index, LightState lightState) {
        j.h(lightState, "lightState");
        return new ColorPreset(index, lightState);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ColorPreset)) {
            return false;
        }
        ColorPreset colorPreset = (ColorPreset) other;
        return this.index == colorPreset.index && j.c(this.lightState, colorPreset.lightState);
    }

    public final int getIndex() {
        return this.index;
    }

    public final LightState getLightState() {
        return this.lightState;
    }

    public int hashCode() {
        return (Integer.hashCode(this.index) * 31) + this.lightState.hashCode();
    }

    public String toString() {
        return "ColorPreset(index=" + this.index + ", lightState=" + this.lightState + ')';
    }
}
