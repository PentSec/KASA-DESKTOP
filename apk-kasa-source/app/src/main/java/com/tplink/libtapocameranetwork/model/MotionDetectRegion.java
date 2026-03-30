package com.tplink.libtapocameranetwork.model;

import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B'\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007B%\u0012\u0006\u0010\u0006\u001a\u00020\b\u0012\u0006\u0010\u0005\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0002\u0010\u000bJ\t\u0010\u0011\u001a\u00020\bHÆ\u0003J\t\u0010\u0012\u001a\u00020\bHÆ\u0003J\t\u0010\u0013\u001a\u00020\bHÆ\u0003J\t\u0010\u0014\u001a\u00020\bHÆ\u0003J1\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\b2\b\b\u0002\u0010\u0005\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001a\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0006\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0016\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0016\u0010\n\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/MotionDetectRegion;", "", "start", "", "top", "width", "height", "(IIII)V", "", "x", "y", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getHeight", "()Ljava/lang/String;", "getWidth", "getX", "getY", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class MotionDetectRegion {
    private final String height;
    private final String width;

    @z3.c("x_coor")
    private final String x;

    @z3.c("y_coor")
    private final String y;

    public MotionDetectRegion(String height, String width, String x11, String y11) {
        j.h(height, "height");
        j.h(width, "width");
        j.h(x11, "x");
        j.h(y11, "y");
        this.height = height;
        this.width = width;
        this.x = x11;
        this.y = y11;
    }

    public static /* synthetic */ MotionDetectRegion copy$default(MotionDetectRegion motionDetectRegion, String str, String str2, String str3, String str4, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = motionDetectRegion.height;
        }
        if ((i11 & 2) != 0) {
            str2 = motionDetectRegion.width;
        }
        if ((i11 & 4) != 0) {
            str3 = motionDetectRegion.x;
        }
        if ((i11 & 8) != 0) {
            str4 = motionDetectRegion.y;
        }
        return motionDetectRegion.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getHeight() {
        return this.height;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getX() {
        return this.x;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getY() {
        return this.y;
    }

    public final MotionDetectRegion copy(String height, String width, String x11, String y11) {
        j.h(height, "height");
        j.h(width, "width");
        j.h(x11, "x");
        j.h(y11, "y");
        return new MotionDetectRegion(height, width, x11, y11);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MotionDetectRegion)) {
            return false;
        }
        MotionDetectRegion motionDetectRegion = (MotionDetectRegion) other;
        return j.c(this.height, motionDetectRegion.height) && j.c(this.width, motionDetectRegion.width) && j.c(this.x, motionDetectRegion.x) && j.c(this.y, motionDetectRegion.y);
    }

    public final String getHeight() {
        return this.height;
    }

    public final String getWidth() {
        return this.width;
    }

    public final String getX() {
        return this.x;
    }

    public final String getY() {
        return this.y;
    }

    public int hashCode() {
        return (((((this.height.hashCode() * 31) + this.width.hashCode()) * 31) + this.x.hashCode()) * 31) + this.y.hashCode();
    }

    public String toString() {
        return "MotionDetectRegion(height=" + this.height + ", width=" + this.width + ", x=" + this.x + ", y=" + this.y + ')';
    }

    public MotionDetectRegion(int i11, int i12, int i13, int i14) {
        this(String.valueOf(i14), String.valueOf(i13), String.valueOf(i11), String.valueOf(i12));
    }
}
