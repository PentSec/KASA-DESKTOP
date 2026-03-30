package com.tplink.libtapocameranetwork.model;

import com.tplink.libtpcommonstream.stream.control.common.PreviewAudio;
import com.tplinkra.iot.events.EventConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\n\u001a\u00020\u0006HÆ\u0003J\u0013\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\f\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0011"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/TargetTrackInfo;", "", PreviewAudio.AUDIO_ENABLE, "", "(Z)V", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "", "(Ljava/lang/String;)V", "getEnabled", "()Ljava/lang/String;", "component1", "copy", "equals", "other", "hashCode", "", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class TargetTrackInfo {
    private final String enabled;

    public TargetTrackInfo(String enabled) {
        j.h(enabled, "enabled");
        this.enabled = enabled;
    }

    public static /* synthetic */ TargetTrackInfo copy$default(TargetTrackInfo targetTrackInfo, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = targetTrackInfo.enabled;
        }
        return targetTrackInfo.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEnabled() {
        return this.enabled;
    }

    public final TargetTrackInfo copy(String enabled) {
        j.h(enabled, "enabled");
        return new TargetTrackInfo(enabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof TargetTrackInfo) && j.c(this.enabled, ((TargetTrackInfo) other).enabled);
    }

    public final String getEnabled() {
        return this.enabled;
    }

    public int hashCode() {
        return this.enabled.hashCode();
    }

    public String toString() {
        return "TargetTrackInfo(enabled=" + this.enabled + ')';
    }

    public TargetTrackInfo(boolean z11) {
        this(z11 ? "on" : "off");
    }
}
