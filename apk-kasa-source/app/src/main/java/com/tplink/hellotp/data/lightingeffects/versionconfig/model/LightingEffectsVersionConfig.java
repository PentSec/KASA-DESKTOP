package com.tplink.hellotp.data.lightingeffects.versionconfig.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: LightingEffectsVersionConfig.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u0011\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\n\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\"\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0012"}, d2 = {"Lcom/tplink/hellotp/data/lightingeffects/versionconfig/model/LightingEffectsVersionConfig;", "", "devices", "", "Lcom/tplink/hellotp/data/lightingeffects/versionconfig/model/LightingEffectConfigDevice;", "(Ljava/util/List;)V", "getDevices", "()Ljava/util/List;", "setDevices", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class LightingEffectsVersionConfig {
    private List<LightingEffectConfigDevice> devices;

    public LightingEffectsVersionConfig(List<LightingEffectConfigDevice> list) {
        this.devices = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LightingEffectsVersionConfig copy$default(LightingEffectsVersionConfig lightingEffectsVersionConfig, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = lightingEffectsVersionConfig.devices;
        }
        return lightingEffectsVersionConfig.copy(list);
    }

    public final List<LightingEffectConfigDevice> component1() {
        return this.devices;
    }

    public final LightingEffectsVersionConfig copy(List<LightingEffectConfigDevice> devices) {
        return new LightingEffectsVersionConfig(devices);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof LightingEffectsVersionConfig) && j.c(this.devices, ((LightingEffectsVersionConfig) other).devices);
    }

    public final List<LightingEffectConfigDevice> getDevices() {
        return this.devices;
    }

    public int hashCode() {
        List<LightingEffectConfigDevice> list = this.devices;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final void setDevices(List<LightingEffectConfigDevice> list) {
        this.devices = list;
    }

    public String toString() {
        return "LightingEffectsVersionConfig(devices=" + this.devices + ')';
    }
}
