package com.tplink.libtapocameranetwork.model;

import com.tplinkra.iot.events.EventConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\n\u001a\u00020\u0005HÆ\u0003J\u0013\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\f\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0005HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/CommonStatus;", "", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "", "(Z)V", "", "(Ljava/lang/String;)V", "getEnabled", "()Ljava/lang/String;", "setEnabled", "component1", "copy", "equals", "other", "hashCode", "", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class CommonStatus {

    @z3.c(EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED)
    private String enabled;

    public CommonStatus(String enabled) {
        j.h(enabled, "enabled");
        this.enabled = enabled;
    }

    public static /* synthetic */ CommonStatus copy$default(CommonStatus commonStatus, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = commonStatus.enabled;
        }
        return commonStatus.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEnabled() {
        return this.enabled;
    }

    public final CommonStatus copy(String enabled) {
        j.h(enabled, "enabled");
        return new CommonStatus(enabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CommonStatus) && j.c(this.enabled, ((CommonStatus) other).enabled);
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
        return "CommonStatus(enabled=" + this.enabled + ')';
    }

    public CommonStatus(boolean z11) {
        this(z11 ? "on" : "off");
    }
}
