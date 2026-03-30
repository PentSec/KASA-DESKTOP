package com.tplink.libtapocameranetwork.model;

import com.tplinkra.iot.events.EventConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u0010"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/RecordAudioInfo;", "", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "", "(Ljava/lang/String;)V", "getEnabled", "()Ljava/lang/String;", "setEnabled", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class RecordAudioInfo {
    private String enabled;

    public RecordAudioInfo(String enabled) {
        j.h(enabled, "enabled");
        this.enabled = enabled;
    }

    public static /* synthetic */ RecordAudioInfo copy$default(RecordAudioInfo recordAudioInfo, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = recordAudioInfo.enabled;
        }
        return recordAudioInfo.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEnabled() {
        return this.enabled;
    }

    public final RecordAudioInfo copy(String enabled) {
        j.h(enabled, "enabled");
        return new RecordAudioInfo(enabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof RecordAudioInfo) && j.c(this.enabled, ((RecordAudioInfo) other).enabled);
    }

    public final String getEnabled() {
        return this.enabled;
    }

    public int hashCode() {
        return this.enabled.hashCode();
    }

    public final void setEnabled(String str) {
        j.h(str, "<set-?>");
        this.enabled = str;
    }

    public String toString() {
        return "RecordAudioInfo(enabled=" + this.enabled + ')';
    }
}
