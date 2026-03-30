package com.tplink.libtapocameranetwork.model;

import com.tplinkra.iot.devices.smartplug.AbstractSmartPlug;
import io.netty.handler.codec.rtsp.RtspHeaders;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010J\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0016"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/Light;", "", RtspHeaders.Values.MODE, "", "infrared", "(Ljava/lang/String;Ljava/lang/String;)V", "getInfrared", "()Ljava/lang/String;", AbstractSmartPlug.getMode, "component1", "component2", "copy", "equals", "", "other", "getLightFrequencyMode", "Lcom/tplink/libtapocameranetwork/model/LightFrequencyMode;", "getNightMode", "Lcom/tplink/libtapocameranetwork/model/NightMode;", "hashCode", "", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class Light {

    @z3.c("inf_type")
    private final String infrared;

    @z3.c("light_freq_mode")
    private final String mode;

    public Light(String str, String str2) {
        this.mode = str;
        this.infrared = str2;
    }

    public static /* synthetic */ Light copy$default(Light light, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = light.mode;
        }
        if ((i11 & 2) != 0) {
            str2 = light.infrared;
        }
        return light.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMode() {
        return this.mode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getInfrared() {
        return this.infrared;
    }

    public final Light copy(String mode, String infrared) {
        return new Light(mode, infrared);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Light)) {
            return false;
        }
        Light light = (Light) other;
        return j.c(this.mode, light.mode) && j.c(this.infrared, light.infrared);
    }

    public final String getInfrared() {
        return this.infrared;
    }

    public final LightFrequencyMode getLightFrequencyMode() {
        String str = this.mode;
        if (str != null) {
            return LightFrequencyMode.INSTANCE.fromString(str);
        }
        return null;
    }

    public final String getMode() {
        return this.mode;
    }

    public final NightMode getNightMode() {
        String str = this.infrared;
        if (str != null) {
            return NightMode.INSTANCE.fromString(str);
        }
        return null;
    }

    public int hashCode() {
        String str = this.mode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.infrared;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "Light(mode=" + this.mode + ", infrared=" + this.infrared + ')';
    }
}
