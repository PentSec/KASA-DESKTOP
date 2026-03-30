package com.tplink.libtapocameranetwork.model;

import com.tplinkra.iot.events.EventConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/TamperDetectConfig;", "", "digitalSensitivity", "", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "sensitivity", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDigitalSensitivity", "()Ljava/lang/String;", "getEnabled", "getSensitivity", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class TamperDetectConfig {

    @z3.c("digital_sensitivity")
    private final String digitalSensitivity;
    private final String enabled;
    private final String sensitivity;

    public TamperDetectConfig(String str, String str2, String str3) {
        this.digitalSensitivity = str;
        this.enabled = str2;
        this.sensitivity = str3;
    }

    public static /* synthetic */ TamperDetectConfig copy$default(TamperDetectConfig tamperDetectConfig, String str, String str2, String str3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = tamperDetectConfig.digitalSensitivity;
        }
        if ((i11 & 2) != 0) {
            str2 = tamperDetectConfig.enabled;
        }
        if ((i11 & 4) != 0) {
            str3 = tamperDetectConfig.sensitivity;
        }
        return tamperDetectConfig.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDigitalSensitivity() {
        return this.digitalSensitivity;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSensitivity() {
        return this.sensitivity;
    }

    public final TamperDetectConfig copy(String digitalSensitivity, String enabled, String sensitivity) {
        return new TamperDetectConfig(digitalSensitivity, enabled, sensitivity);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TamperDetectConfig)) {
            return false;
        }
        TamperDetectConfig tamperDetectConfig = (TamperDetectConfig) other;
        return j.c(this.digitalSensitivity, tamperDetectConfig.digitalSensitivity) && j.c(this.enabled, tamperDetectConfig.enabled) && j.c(this.sensitivity, tamperDetectConfig.sensitivity);
    }

    public final String getDigitalSensitivity() {
        return this.digitalSensitivity;
    }

    public final String getEnabled() {
        return this.enabled;
    }

    public final String getSensitivity() {
        return this.sensitivity;
    }

    public int hashCode() {
        String str = this.digitalSensitivity;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.enabled;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.sensitivity;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "TamperDetectConfig(digitalSensitivity=" + this.digitalSensitivity + ", enabled=" + this.enabled + ", sensitivity=" + this.sensitivity + ')';
    }
}
