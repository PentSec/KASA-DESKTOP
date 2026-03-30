package com.tplink.libtapocameranetwork.model;

import com.tplink.libtpcommonstream.stream.control.common.PreviewAudio;
import com.tplinkra.iot.devices.sensor.AbstractSensor;
import com.tplinkra.iot.events.EventConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006B\u0019\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001R \u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/DetectionBean;", "", PreviewAudio.AUDIO_ENABLE, "", "sensitivity", "", "(ZLjava/lang/String;)V", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "(Ljava/lang/String;Ljava/lang/String;)V", "getEnabled", "()Ljava/lang/String;", "setEnabled", "(Ljava/lang/String;)V", "getSensitivity", AbstractSensor.setSensitivity, "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class DetectionBean {

    @z3.c(EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED)
    private String enabled;

    @z3.c("sensitivity")
    private String sensitivity;

    public DetectionBean(String str, String str2) {
        this.enabled = str;
        this.sensitivity = str2;
    }

    public static /* synthetic */ DetectionBean copy$default(DetectionBean detectionBean, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = detectionBean.enabled;
        }
        if ((i11 & 2) != 0) {
            str2 = detectionBean.sensitivity;
        }
        return detectionBean.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSensitivity() {
        return this.sensitivity;
    }

    public final DetectionBean copy(String enabled, String sensitivity) {
        return new DetectionBean(enabled, sensitivity);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DetectionBean)) {
            return false;
        }
        DetectionBean detectionBean = (DetectionBean) other;
        return j.c(this.enabled, detectionBean.enabled) && j.c(this.sensitivity, detectionBean.sensitivity);
    }

    public final String getEnabled() {
        return this.enabled;
    }

    public final String getSensitivity() {
        return this.sensitivity;
    }

    public int hashCode() {
        String str = this.enabled;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.sensitivity;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setEnabled(String str) {
        this.enabled = str;
    }

    public final void setSensitivity(String str) {
        this.sensitivity = str;
    }

    public String toString() {
        return "DetectionBean(enabled=" + this.enabled + ", sensitivity=" + this.sensitivity + ')';
    }

    public DetectionBean(boolean z11, String str) {
        this(z11 ? "on" : "off", str);
    }
}
