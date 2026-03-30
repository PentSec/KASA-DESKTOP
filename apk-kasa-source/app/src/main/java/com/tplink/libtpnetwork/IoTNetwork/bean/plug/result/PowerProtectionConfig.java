package com.tplink.libtpnetwork.IoTNetwork.bean.plug.result;

import com.tplinkra.iot.events.EventConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: PowerResult.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\fJ$\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/plug/result/PowerProtectionConfig;", "", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "", "protectionPower", "", "(ZLjava/lang/Integer;)V", "getEnabled", "()Z", "setEnabled", "(Z)V", "getProtectionPower", "()Ljava/lang/Integer;", "setProtectionPower", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "component1", "component2", "copy", "(ZLjava/lang/Integer;)Lcom/tplink/libtpnetwork/IoTNetwork/bean/plug/result/PowerProtectionConfig;", "equals", "other", "hashCode", "toString", "", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class PowerProtectionConfig {

    @c(EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED)
    private boolean enabled;

    @c("protection_power")
    private Integer protectionPower;

    public PowerProtectionConfig(boolean z11, Integer num) {
        this.enabled = z11;
        this.protectionPower = num;
    }

    public static /* synthetic */ PowerProtectionConfig copy$default(PowerProtectionConfig powerProtectionConfig, boolean z11, Integer num, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = powerProtectionConfig.enabled;
        }
        if ((i11 & 2) != 0) {
            num = powerProtectionConfig.protectionPower;
        }
        return powerProtectionConfig.copy(z11, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getProtectionPower() {
        return this.protectionPower;
    }

    public final PowerProtectionConfig copy(boolean enabled, Integer protectionPower) {
        return new PowerProtectionConfig(enabled, protectionPower);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PowerProtectionConfig)) {
            return false;
        }
        PowerProtectionConfig powerProtectionConfig = (PowerProtectionConfig) other;
        return this.enabled == powerProtectionConfig.enabled && j.c(this.protectionPower, powerProtectionConfig.protectionPower);
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final Integer getProtectionPower() {
        return this.protectionPower;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public int hashCode() {
        boolean z11 = this.enabled;
        ?? r02 = z11;
        if (z11) {
            r02 = 1;
        }
        int i11 = r02 * 31;
        Integer num = this.protectionPower;
        return i11 + (num == null ? 0 : num.hashCode());
    }

    public final void setEnabled(boolean z11) {
        this.enabled = z11;
    }

    public final void setProtectionPower(Integer num) {
        this.protectionPower = num;
    }

    public String toString() {
        return "PowerProtectionConfig(enabled=" + this.enabled + ", protectionPower=" + this.protectionPower + ')';
    }
}
