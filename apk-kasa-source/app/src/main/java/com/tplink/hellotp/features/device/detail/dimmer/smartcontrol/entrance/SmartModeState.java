package com.tplink.hellotp.features.device.detail.dimmer.smartcontrol.entrance;

import com.tplinkra.iot.devices.smartplug.impl.model.SmartMode;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: SmartModeState.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\f\u0010\u0010\u001a\u0004\b\n\u0010\u0011¨\u0006\u0016"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/dimmer/smartcontrol/entrance/SmartModeState;", "", "", "toString", "", "hashCode", "other", "", "equals", "Lcom/tplinkra/iot/devices/smartplug/impl/model/SmartMode;", "a", "Lcom/tplinkra/iot/devices/smartplug/impl/model/SmartMode;", "c", "()Lcom/tplinkra/iot/devices/smartplug/impl/model/SmartMode;", "smartMode", "b", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "motionSensorEnabled", "lightSensorEnabled", "<init>", "(Lcom/tplinkra/iot/devices/smartplug/impl/model/SmartMode;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class SmartModeState {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final SmartMode smartMode;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final Boolean motionSensorEnabled;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final Boolean lightSensorEnabled;

    public SmartModeState(SmartMode smartMode, Boolean bool, Boolean bool2) {
        this.smartMode = smartMode;
        this.motionSensorEnabled = bool;
        this.lightSensorEnabled = bool2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Boolean getLightSensorEnabled() {
        return this.lightSensorEnabled;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Boolean getMotionSensorEnabled() {
        return this.motionSensorEnabled;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final SmartMode getSmartMode() {
        return this.smartMode;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SmartModeState)) {
            return false;
        }
        SmartModeState smartModeState = (SmartModeState) other;
        return j.c(this.smartMode, smartModeState.smartMode) && j.c(this.motionSensorEnabled, smartModeState.motionSensorEnabled) && j.c(this.lightSensorEnabled, smartModeState.lightSensorEnabled);
    }

    public int hashCode() {
        SmartMode smartMode = this.smartMode;
        int iHashCode = (smartMode == null ? 0 : smartMode.hashCode()) * 31;
        Boolean bool = this.motionSensorEnabled;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.lightSensorEnabled;
        return iHashCode2 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public String toString() {
        return "SmartModeState(smartMode=" + this.smartMode + ", motionSensorEnabled=" + this.motionSensorEnabled + ", lightSensorEnabled=" + this.lightSensorEnabled + ')';
    }
}
