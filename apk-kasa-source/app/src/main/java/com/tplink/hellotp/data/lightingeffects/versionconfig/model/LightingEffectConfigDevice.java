package com.tplink.hellotp.data.lightingeffects.versionconfig.model;

import com.tplinkra.db.android.model.Device;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: LightingEffectsVersionConfig.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0002\u0010\bJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J3\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\"\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/tplink/hellotp/data/lightingeffects/versionconfig/model/LightingEffectConfigDevice;", "", "model", "", Device.HARDWARE_VERSION, "firmwareVersion", "", "Lcom/tplink/hellotp/data/lightingeffects/versionconfig/model/FirmwareVersion;", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getFirmwareVersion", "()Ljava/util/List;", "setFirmwareVersion", "(Ljava/util/List;)V", "getHardwareVersion", "()Ljava/lang/String;", "getModel", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class LightingEffectConfigDevice {
    private List<FirmwareVersion> firmwareVersion;
    private final String hardwareVersion;
    private final String model;

    public LightingEffectConfigDevice(String str, String str2, List<FirmwareVersion> list) {
        this.model = str;
        this.hardwareVersion = str2;
        this.firmwareVersion = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LightingEffectConfigDevice copy$default(LightingEffectConfigDevice lightingEffectConfigDevice, String str, String str2, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = lightingEffectConfigDevice.model;
        }
        if ((i11 & 2) != 0) {
            str2 = lightingEffectConfigDevice.hardwareVersion;
        }
        if ((i11 & 4) != 0) {
            list = lightingEffectConfigDevice.firmwareVersion;
        }
        return lightingEffectConfigDevice.copy(str, str2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getModel() {
        return this.model;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getHardwareVersion() {
        return this.hardwareVersion;
    }

    public final List<FirmwareVersion> component3() {
        return this.firmwareVersion;
    }

    public final LightingEffectConfigDevice copy(String model, String hardwareVersion, List<FirmwareVersion> firmwareVersion) {
        return new LightingEffectConfigDevice(model, hardwareVersion, firmwareVersion);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LightingEffectConfigDevice)) {
            return false;
        }
        LightingEffectConfigDevice lightingEffectConfigDevice = (LightingEffectConfigDevice) other;
        return j.c(this.model, lightingEffectConfigDevice.model) && j.c(this.hardwareVersion, lightingEffectConfigDevice.hardwareVersion) && j.c(this.firmwareVersion, lightingEffectConfigDevice.firmwareVersion);
    }

    public final List<FirmwareVersion> getFirmwareVersion() {
        return this.firmwareVersion;
    }

    public final String getHardwareVersion() {
        return this.hardwareVersion;
    }

    public final String getModel() {
        return this.model;
    }

    public int hashCode() {
        String str = this.model;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.hardwareVersion;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<FirmwareVersion> list = this.firmwareVersion;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final void setFirmwareVersion(List<FirmwareVersion> list) {
        this.firmwareVersion = list;
    }

    public String toString() {
        return "LightingEffectConfigDevice(model=" + this.model + ", hardwareVersion=" + this.hardwareVersion + ", firmwareVersion=" + this.firmwareVersion + ')';
    }
}
