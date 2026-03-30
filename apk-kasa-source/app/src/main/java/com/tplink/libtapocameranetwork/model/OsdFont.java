package com.tplink.libtapocameranetwork.model;

import com.google.firebase.messaging.Constants;
import com.tplinkra.iot.devices.smartplug.impl.model.CurrentSmartMode;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J1\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/OsdFont;", "", "size", "", "color", "colorType", Constants.ScionAnalytics.MessageType.DISPLAY_NOTIFICATION, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getColor", "()Ljava/lang/String;", "getColorType", "getDisplay", "getSize", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class OsdFont {
    private final String color;

    @z3.c("color_type")
    private final String colorType;
    private final String display;
    private final String size;

    public OsdFont() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ OsdFont copy$default(OsdFont osdFont, String str, String str2, String str3, String str4, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = osdFont.size;
        }
        if ((i11 & 2) != 0) {
            str2 = osdFont.color;
        }
        if ((i11 & 4) != 0) {
            str3 = osdFont.colorType;
        }
        if ((i11 & 8) != 0) {
            str4 = osdFont.display;
        }
        return osdFont.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSize() {
        return this.size;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getColor() {
        return this.color;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getColorType() {
        return this.colorType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDisplay() {
        return this.display;
    }

    public final OsdFont copy(String size, String color, String colorType, String display) {
        j.h(size, "size");
        j.h(color, "color");
        j.h(colorType, "colorType");
        j.h(display, "display");
        return new OsdFont(size, color, colorType, display);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OsdFont)) {
            return false;
        }
        OsdFont osdFont = (OsdFont) other;
        return j.c(this.size, osdFont.size) && j.c(this.color, osdFont.color) && j.c(this.colorType, osdFont.colorType) && j.c(this.display, osdFont.display);
    }

    public final String getColor() {
        return this.color;
    }

    public final String getColorType() {
        return this.colorType;
    }

    public final String getDisplay() {
        return this.display;
    }

    public final String getSize() {
        return this.size;
    }

    public int hashCode() {
        return (((((this.size.hashCode() * 31) + this.color.hashCode()) * 31) + this.colorType.hashCode()) * 31) + this.display.hashCode();
    }

    public String toString() {
        return "OsdFont(size=" + this.size + ", color=" + this.color + ", colorType=" + this.colorType + ", display=" + this.display + ')';
    }

    public OsdFont(String size, String color, String colorType, String display) {
        j.h(size, "size");
        j.h(color, "color");
        j.h(colorType, "colorType");
        j.h(display, "display");
        this.size = size;
        this.color = color;
        this.colorType = colorType;
        this.display = display;
    }

    public /* synthetic */ OsdFont(String str, String str2, String str3, String str4, int i11, f fVar) {
        this((i11 & 1) != 0 ? CurrentSmartMode.AUTO_MODE : str, (i11 & 2) != 0 ? "white" : str2, (i11 & 4) != 0 ? CurrentSmartMode.AUTO_MODE : str3, (i11 & 8) != 0 ? "ntnb" : str4);
    }
}
