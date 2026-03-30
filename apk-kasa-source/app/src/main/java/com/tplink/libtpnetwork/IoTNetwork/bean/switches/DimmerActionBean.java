package com.tplink.libtpnetwork.IoTNetwork.bean.switches;

import kotlin.Metadata;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: DimmerActionBean.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b$\u0010%J\u0010\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0000J\t\u0010\u0006\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0007\u001a\u00020\u0005HÆ\u0003J\u0012\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ<\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0013\u001a\u00020\bHÖ\u0001J\u0013\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\f\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\r\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019\"\u0004\b\u001d\u0010\u001bR$\u0010\u000e\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u001e\u001a\u0004\b\u001f\u0010\n\"\u0004\b \u0010!R$\u0010\u000f\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u001e\u001a\u0004\b\"\u0010\n\"\u0004\b#\u0010!¨\u0006&"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/switches/DimmerActionBean;", "", "rhs", "Lpf0/j;", "mergeFrom", "", "component1", "component2", "", "component3", "()Ljava/lang/Integer;", "component4", "doubleTap", "longPress", "gentleOn", "gentleOff", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/tplink/libtpnetwork/IoTNetwork/bean/switches/DimmerActionBean;", "toString", "hashCode", "other", "", "equals", "Ljava/lang/String;", "getDoubleTap", "()Ljava/lang/String;", "setDoubleTap", "(Ljava/lang/String;)V", "getLongPress", "setLongPress", "Ljava/lang/Integer;", "getGentleOn", "setGentleOn", "(Ljava/lang/Integer;)V", "getGentleOff", "setGentleOff", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class DimmerActionBean {

    @c("double_click")
    private String doubleTap;

    @c("gentle_off")
    private Integer gentleOff;

    @c("gentle_on")
    private Integer gentleOn;

    @c("long_press")
    private String longPress;

    public DimmerActionBean(String doubleTap, String longPress, Integer num, Integer num2) {
        j.h(doubleTap, "doubleTap");
        j.h(longPress, "longPress");
        this.doubleTap = doubleTap;
        this.longPress = longPress;
        this.gentleOn = num;
        this.gentleOff = num2;
    }

    public static /* synthetic */ DimmerActionBean copy$default(DimmerActionBean dimmerActionBean, String str, String str2, Integer num, Integer num2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = dimmerActionBean.doubleTap;
        }
        if ((i11 & 2) != 0) {
            str2 = dimmerActionBean.longPress;
        }
        if ((i11 & 4) != 0) {
            num = dimmerActionBean.gentleOn;
        }
        if ((i11 & 8) != 0) {
            num2 = dimmerActionBean.gentleOff;
        }
        return dimmerActionBean.copy(str, str2, num, num2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDoubleTap() {
        return this.doubleTap;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLongPress() {
        return this.longPress;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getGentleOn() {
        return this.gentleOn;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getGentleOff() {
        return this.gentleOff;
    }

    public final DimmerActionBean copy(String doubleTap, String longPress, Integer gentleOn, Integer gentleOff) {
        j.h(doubleTap, "doubleTap");
        j.h(longPress, "longPress");
        return new DimmerActionBean(doubleTap, longPress, gentleOn, gentleOff);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DimmerActionBean)) {
            return false;
        }
        DimmerActionBean dimmerActionBean = (DimmerActionBean) other;
        return j.c(this.doubleTap, dimmerActionBean.doubleTap) && j.c(this.longPress, dimmerActionBean.longPress) && j.c(this.gentleOn, dimmerActionBean.gentleOn) && j.c(this.gentleOff, dimmerActionBean.gentleOff);
    }

    public final String getDoubleTap() {
        return this.doubleTap;
    }

    public final Integer getGentleOff() {
        return this.gentleOff;
    }

    public final Integer getGentleOn() {
        return this.gentleOn;
    }

    public final String getLongPress() {
        return this.longPress;
    }

    public int hashCode() {
        int iHashCode = ((this.doubleTap.hashCode() * 31) + this.longPress.hashCode()) * 31;
        Integer num = this.gentleOn;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.gentleOff;
        return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    public final void mergeFrom(DimmerActionBean dimmerActionBean) {
        if (dimmerActionBean == null) {
            return;
        }
        if (!j.c(dimmerActionBean.doubleTap, this.doubleTap)) {
            this.doubleTap = dimmerActionBean.doubleTap;
        }
        if (!j.c(dimmerActionBean.longPress, this.longPress)) {
            this.longPress = dimmerActionBean.longPress;
        }
        if (!j.c(dimmerActionBean.gentleOn, this.gentleOn)) {
            this.gentleOn = dimmerActionBean.gentleOn;
        }
        if (j.c(dimmerActionBean.gentleOff, this.gentleOff)) {
            return;
        }
        this.gentleOff = dimmerActionBean.gentleOff;
    }

    public final void setDoubleTap(String str) {
        j.h(str, "<set-?>");
        this.doubleTap = str;
    }

    public final void setGentleOff(Integer num) {
        this.gentleOff = num;
    }

    public final void setGentleOn(Integer num) {
        this.gentleOn = num;
    }

    public final void setLongPress(String str) {
        j.h(str, "<set-?>");
        this.longPress = str;
    }

    public String toString() {
        return "DimmerActionBean(doubleTap=" + this.doubleTap + ", longPress=" + this.longPress + ", gentleOn=" + this.gentleOn + ", gentleOff=" + this.gentleOff + ')';
    }
}
