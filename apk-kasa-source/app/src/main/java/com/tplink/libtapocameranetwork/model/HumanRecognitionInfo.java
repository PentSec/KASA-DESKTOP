package com.tplink.libtapocameranetwork.model;

import com.tplink.libtpcommonstream.stream.control.common.PreviewAudio;
import com.tplinkra.iot.events.EventConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006B\u0017\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\t\u0010\r\u001a\u00020\bHÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\bHÆ\u0003J\u001f\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0013\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/HumanRecognitionInfo;", "", PreviewAudio.AUDIO_ENABLE, "", "sensitivity", "", "(ZLjava/lang/Integer;)V", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "", "(Ljava/lang/String;Ljava/lang/String;)V", "getEnabled", "()Ljava/lang/String;", "getSensitivity", "component1", "component2", "copy", "equals", "other", "hashCode", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class HumanRecognitionInfo {
    private final String enabled;
    private final String sensitivity;

    public HumanRecognitionInfo(String enabled, String str) {
        j.h(enabled, "enabled");
        this.enabled = enabled;
        this.sensitivity = str;
    }

    public static /* synthetic */ HumanRecognitionInfo copy$default(HumanRecognitionInfo humanRecognitionInfo, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = humanRecognitionInfo.enabled;
        }
        if ((i11 & 2) != 0) {
            str2 = humanRecognitionInfo.sensitivity;
        }
        return humanRecognitionInfo.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSensitivity() {
        return this.sensitivity;
    }

    public final HumanRecognitionInfo copy(String enabled, String sensitivity) {
        j.h(enabled, "enabled");
        return new HumanRecognitionInfo(enabled, sensitivity);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HumanRecognitionInfo)) {
            return false;
        }
        HumanRecognitionInfo humanRecognitionInfo = (HumanRecognitionInfo) other;
        return j.c(this.enabled, humanRecognitionInfo.enabled) && j.c(this.sensitivity, humanRecognitionInfo.sensitivity);
    }

    public final String getEnabled() {
        return this.enabled;
    }

    public final String getSensitivity() {
        return this.sensitivity;
    }

    public int hashCode() {
        int iHashCode = this.enabled.hashCode() * 31;
        String str = this.sensitivity;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "HumanRecognitionInfo(enabled=" + this.enabled + ", sensitivity=" + this.sensitivity + ')';
    }

    public HumanRecognitionInfo(boolean z11, Integer num) {
        this(z11 ? "on" : "off", num != null ? num.toString() : null);
    }
}
