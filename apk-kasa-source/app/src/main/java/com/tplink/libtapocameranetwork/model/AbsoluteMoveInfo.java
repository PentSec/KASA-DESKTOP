package com.tplink.libtapocameranetwork.model;

import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u0004R \u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\t\"\u0004\b\f\u0010\u0004¨\u0006\u0016"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/AbsoluteMoveInfo;", "", "x", "", "(Ljava/lang/String;)V", "positionX", "positionY", "(Ljava/lang/String;Ljava/lang/String;)V", "getPositionX", "()Ljava/lang/String;", "setPositionX", "getPositionY", "setPositionY", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class AbsoluteMoveInfo {

    @z3.c("position_pan")
    private String positionX;

    @z3.c("position_tilt")
    private String positionY;

    public AbsoluteMoveInfo(String str, String str2) {
        this.positionX = str;
        this.positionY = str2;
    }

    public static /* synthetic */ AbsoluteMoveInfo copy$default(AbsoluteMoveInfo absoluteMoveInfo, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = absoluteMoveInfo.positionX;
        }
        if ((i11 & 2) != 0) {
            str2 = absoluteMoveInfo.positionY;
        }
        return absoluteMoveInfo.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPositionX() {
        return this.positionX;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPositionY() {
        return this.positionY;
    }

    public final AbsoluteMoveInfo copy(String positionX, String positionY) {
        return new AbsoluteMoveInfo(positionX, positionY);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AbsoluteMoveInfo)) {
            return false;
        }
        AbsoluteMoveInfo absoluteMoveInfo = (AbsoluteMoveInfo) other;
        return j.c(this.positionX, absoluteMoveInfo.positionX) && j.c(this.positionY, absoluteMoveInfo.positionY);
    }

    public final String getPositionX() {
        return this.positionX;
    }

    public final String getPositionY() {
        return this.positionY;
    }

    public int hashCode() {
        String str = this.positionX;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.positionY;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setPositionX(String str) {
        this.positionX = str;
    }

    public final void setPositionY(String str) {
        this.positionY = str;
    }

    public String toString() {
        return "AbsoluteMoveInfo(positionX=" + this.positionX + ", positionY=" + this.positionY + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbsoluteMoveInfo(String x11) {
        this(x11, "0");
        j.h(x11, "x");
    }
}
