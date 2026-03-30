package com.tplink.libtapocameranetwork.model;

import com.tplinkra.iot.devices.smartplug.AbstractSmartPlug;
import com.tplinkra.iot.events.EventConstants;
import io.netty.handler.codec.rtsp.RtspHeaders;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/UpnpInfo;", "", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "", RtspHeaders.Values.MODE, "(Ljava/lang/String;Ljava/lang/String;)V", "getEnabled", "()Ljava/lang/String;", "setEnabled", "(Ljava/lang/String;)V", AbstractSmartPlug.getMode, AbstractSmartPlug.setMode, "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class UpnpInfo {
    private String enabled;
    private String mode;

    public UpnpInfo(String str, String str2) {
        this.enabled = str;
        this.mode = str2;
    }

    public static /* synthetic */ UpnpInfo copy$default(UpnpInfo upnpInfo, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = upnpInfo.enabled;
        }
        if ((i11 & 2) != 0) {
            str2 = upnpInfo.mode;
        }
        return upnpInfo.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMode() {
        return this.mode;
    }

    public final UpnpInfo copy(String enabled, String mode) {
        return new UpnpInfo(enabled, mode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpnpInfo)) {
            return false;
        }
        UpnpInfo upnpInfo = (UpnpInfo) other;
        return j.c(this.enabled, upnpInfo.enabled) && j.c(this.mode, upnpInfo.mode);
    }

    public final String getEnabled() {
        return this.enabled;
    }

    public final String getMode() {
        return this.mode;
    }

    public int hashCode() {
        String str = this.enabled;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.mode;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setEnabled(String str) {
        this.enabled = str;
    }

    public final void setMode(String str) {
        this.mode = str;
    }

    public String toString() {
        return "UpnpInfo(enabled=" + this.enabled + ", mode=" + this.mode + ')';
    }
}
