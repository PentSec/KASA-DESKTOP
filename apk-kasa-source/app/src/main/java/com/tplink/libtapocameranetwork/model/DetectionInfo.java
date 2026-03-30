package com.tplink.libtapocameranetwork.model;

import com.tplinkra.iot.events.EventConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: ModelAdapter.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/DetectionInfo;", "", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "", "(Ljava/lang/String;)V", "getEnabled", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class DetectionInfo {
    private final String enabled;

    public DetectionInfo(String str) {
        this.enabled = str;
    }

    public static /* synthetic */ DetectionInfo copy$default(DetectionInfo detectionInfo, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = detectionInfo.enabled;
        }
        return detectionInfo.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEnabled() {
        return this.enabled;
    }

    public final DetectionInfo copy(String enabled) {
        return new DetectionInfo(enabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DetectionInfo) && j.c(this.enabled, ((DetectionInfo) other).enabled);
    }

    public final String getEnabled() {
        return this.enabled;
    }

    public int hashCode() {
        String str = this.enabled;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return "DetectionInfo(enabled=" + this.enabled + ')';
    }
}
