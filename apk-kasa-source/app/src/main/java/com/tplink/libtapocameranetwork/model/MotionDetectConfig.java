package com.tplink.libtapocameranetwork.model;

import com.tplink.libtapocameranetwork.model.OptionSwitch;
import com.tplinkra.iot.events.EventConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0086\b\u0018\u00002\u00020\u0001B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007B+\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u0004\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010\u0014\u001a\u00020\tHÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\tHÆ\u0003J7\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0004\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001b\u001a\u00020\tHÖ\u0001R \u0010\b\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0013\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\r¨\u0006\u001c"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/MotionDetectConfig;", "", "sensitivityValue", "", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "", "enhanced", "(IZLjava/lang/Boolean;)V", "digitalSensitivity", "", "sensitivity", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDigitalSensitivity", "()Ljava/lang/String;", "setDigitalSensitivity", "(Ljava/lang/String;)V", "getEnabled", "getEnhanced", "getSensitivity", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class MotionDetectConfig {

    @z3.c("digital_sensitivity")
    private String digitalSensitivity;
    private final String enabled;
    private final String enhanced;
    private final String sensitivity;

    public MotionDetectConfig(String str, String enabled, String str2, String str3) {
        j.h(enabled, "enabled");
        this.digitalSensitivity = str;
        this.enabled = enabled;
        this.sensitivity = str2;
        this.enhanced = str3;
    }

    public static /* synthetic */ MotionDetectConfig copy$default(MotionDetectConfig motionDetectConfig, String str, String str2, String str3, String str4, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = motionDetectConfig.digitalSensitivity;
        }
        if ((i11 & 2) != 0) {
            str2 = motionDetectConfig.enabled;
        }
        if ((i11 & 4) != 0) {
            str3 = motionDetectConfig.sensitivity;
        }
        if ((i11 & 8) != 0) {
            str4 = motionDetectConfig.enhanced;
        }
        return motionDetectConfig.copy(str, str2, str3, str4);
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

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getEnhanced() {
        return this.enhanced;
    }

    public final MotionDetectConfig copy(String digitalSensitivity, String enabled, String sensitivity, String enhanced) {
        j.h(enabled, "enabled");
        return new MotionDetectConfig(digitalSensitivity, enabled, sensitivity, enhanced);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MotionDetectConfig)) {
            return false;
        }
        MotionDetectConfig motionDetectConfig = (MotionDetectConfig) other;
        return j.c(this.digitalSensitivity, motionDetectConfig.digitalSensitivity) && j.c(this.enabled, motionDetectConfig.enabled) && j.c(this.sensitivity, motionDetectConfig.sensitivity) && j.c(this.enhanced, motionDetectConfig.enhanced);
    }

    public final String getDigitalSensitivity() {
        return this.digitalSensitivity;
    }

    public final String getEnabled() {
        return this.enabled;
    }

    public final String getEnhanced() {
        return this.enhanced;
    }

    public final String getSensitivity() {
        return this.sensitivity;
    }

    public int hashCode() {
        String str = this.digitalSensitivity;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.enabled.hashCode()) * 31;
        String str2 = this.sensitivity;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.enhanced;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final void setDigitalSensitivity(String str) {
        this.digitalSensitivity = str;
    }

    public String toString() {
        return "MotionDetectConfig(digitalSensitivity=" + this.digitalSensitivity + ", enabled=" + this.enabled + ", sensitivity=" + this.sensitivity + ", enhanced=" + this.enhanced + ')';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MotionDetectConfig(int i11, boolean z11, Boolean bool) {
        String strValueOf = String.valueOf(i11);
        OptionSwitch.Companion companion = OptionSwitch.INSTANCE;
        this(strValueOf, companion.fromBoolean(z11).getRaw(), null, bool == null ? null : companion.fromBoolean(bool.booleanValue()).getRaw());
    }
}
