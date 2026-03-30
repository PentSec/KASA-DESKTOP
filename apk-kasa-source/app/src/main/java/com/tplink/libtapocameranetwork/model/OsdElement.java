package com.tplink.libtapocameranetwork.model;

import com.tplinkra.iot.events.EventConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J7\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\tR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\t¨\u0006\u001b"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/OsdElement;", "", "x", "", "y", "text", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getEnabled", "()Ljava/lang/String;", "setEnabled", "(Ljava/lang/String;)V", "getText", "setText", "getX", "getY", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class OsdElement {
    private String enabled;
    private String text;

    @z3.c("x_coor")
    private final String x;

    @z3.c("y_coor")
    private final String y;

    public OsdElement(String str, String str2, String str3, String enabled) {
        j.h(enabled, "enabled");
        this.x = str;
        this.y = str2;
        this.text = str3;
        this.enabled = enabled;
    }

    public static /* synthetic */ OsdElement copy$default(OsdElement osdElement, String str, String str2, String str3, String str4, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = osdElement.x;
        }
        if ((i11 & 2) != 0) {
            str2 = osdElement.y;
        }
        if ((i11 & 4) != 0) {
            str3 = osdElement.text;
        }
        if ((i11 & 8) != 0) {
            str4 = osdElement.enabled;
        }
        return osdElement.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getX() {
        return this.x;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getY() {
        return this.y;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getEnabled() {
        return this.enabled;
    }

    public final OsdElement copy(String x11, String y11, String text, String enabled) {
        j.h(enabled, "enabled");
        return new OsdElement(x11, y11, text, enabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OsdElement)) {
            return false;
        }
        OsdElement osdElement = (OsdElement) other;
        return j.c(this.x, osdElement.x) && j.c(this.y, osdElement.y) && j.c(this.text, osdElement.text) && j.c(this.enabled, osdElement.enabled);
    }

    public final String getEnabled() {
        return this.enabled;
    }

    public final String getText() {
        return this.text;
    }

    public final String getX() {
        return this.x;
    }

    public final String getY() {
        return this.y;
    }

    public int hashCode() {
        String str = this.x;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.y;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.text;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.enabled.hashCode();
    }

    public final void setEnabled(String str) {
        j.h(str, "<set-?>");
        this.enabled = str;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public String toString() {
        return "OsdElement(x=" + this.x + ", y=" + this.y + ", text=" + this.text + ", enabled=" + this.enabled + ')';
    }
}
