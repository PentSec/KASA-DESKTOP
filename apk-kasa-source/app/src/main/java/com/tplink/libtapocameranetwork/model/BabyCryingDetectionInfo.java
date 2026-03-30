package com.tplink.libtapocameranetwork.model;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.tplink.libtpcommonstream.stream.control.common.PreviewAudio;
import com.tplinkra.iot.events.EventConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\tB!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\nB\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u000bB3\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\rJ\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003JA\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u00032\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\f\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000f¨\u0006\u001f"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/BabyCryingDetectionInfo;", "", PreviewAudio.AUDIO_ENABLE, "", "sensitivity", "", "sensitivity_v2", AppMeasurementSdk.ConditionalUserProperty.NAME, "type", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "(ZLjava/lang/String;Ljava/lang/String;)V", "(ZLjava/lang/String;)V", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getEnabled", "()Ljava/lang/String;", "getName", "getSensitivity", "getSensitivity_v2", "getType", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class BabyCryingDetectionInfo {

    @z3.c(EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED)
    private final String enabled;

    @z3.c(AppMeasurementSdk.ConditionalUserProperty.NAME)
    private final String name;

    @z3.c("sensitivity")
    private final String sensitivity;

    @z3.c("sensitivity_v2")
    private final String sensitivity_v2;

    @z3.c("type")
    private final String type;

    public BabyCryingDetectionInfo(String enabled, String sensitivity, String str, String str2, String str3) {
        j.h(enabled, "enabled");
        j.h(sensitivity, "sensitivity");
        this.enabled = enabled;
        this.sensitivity = sensitivity;
        this.sensitivity_v2 = str;
        this.name = str2;
        this.type = str3;
    }

    public static /* synthetic */ BabyCryingDetectionInfo copy$default(BabyCryingDetectionInfo babyCryingDetectionInfo, String str, String str2, String str3, String str4, String str5, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = babyCryingDetectionInfo.enabled;
        }
        if ((i11 & 2) != 0) {
            str2 = babyCryingDetectionInfo.sensitivity;
        }
        String str6 = str2;
        if ((i11 & 4) != 0) {
            str3 = babyCryingDetectionInfo.sensitivity_v2;
        }
        String str7 = str3;
        if ((i11 & 8) != 0) {
            str4 = babyCryingDetectionInfo.name;
        }
        String str8 = str4;
        if ((i11 & 16) != 0) {
            str5 = babyCryingDetectionInfo.type;
        }
        return babyCryingDetectionInfo.copy(str, str6, str7, str8, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSensitivity() {
        return this.sensitivity;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSensitivity_v2() {
        return this.sensitivity_v2;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getType() {
        return this.type;
    }

    public final BabyCryingDetectionInfo copy(String enabled, String sensitivity, String sensitivity_v2, String name, String type) {
        j.h(enabled, "enabled");
        j.h(sensitivity, "sensitivity");
        return new BabyCryingDetectionInfo(enabled, sensitivity, sensitivity_v2, name, type);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BabyCryingDetectionInfo)) {
            return false;
        }
        BabyCryingDetectionInfo babyCryingDetectionInfo = (BabyCryingDetectionInfo) other;
        return j.c(this.enabled, babyCryingDetectionInfo.enabled) && j.c(this.sensitivity, babyCryingDetectionInfo.sensitivity) && j.c(this.sensitivity_v2, babyCryingDetectionInfo.sensitivity_v2) && j.c(this.name, babyCryingDetectionInfo.name) && j.c(this.type, babyCryingDetectionInfo.type);
    }

    public final String getEnabled() {
        return this.enabled;
    }

    public final String getName() {
        return this.name;
    }

    public final String getSensitivity() {
        return this.sensitivity;
    }

    public final String getSensitivity_v2() {
        return this.sensitivity_v2;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = ((this.enabled.hashCode() * 31) + this.sensitivity.hashCode()) * 31;
        String str = this.sensitivity_v2;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.name;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.type;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "BabyCryingDetectionInfo(enabled=" + this.enabled + ", sensitivity=" + this.sensitivity + ", sensitivity_v2=" + this.sensitivity_v2 + ", name=" + this.name + ", type=" + this.type + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BabyCryingDetectionInfo(boolean z11, String sensitivity, String str, String str2, String str3) {
        this(z11 ? "on" : "off", sensitivity, str, str2, str3);
        j.h(sensitivity, "sensitivity");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BabyCryingDetectionInfo(boolean z11, String sensitivity, String str) {
        this(z11 ? "on" : "off", sensitivity, str, (String) null, (String) null);
        j.h(sensitivity, "sensitivity");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BabyCryingDetectionInfo(boolean z11, String sensitivity) {
        this(z11 ? "on" : "off", sensitivity, (String) null, (String) null, (String) null);
        j.h(sensitivity, "sensitivity");
    }
}
