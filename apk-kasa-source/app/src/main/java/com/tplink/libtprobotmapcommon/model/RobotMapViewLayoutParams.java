package com.tplink.libtprobotmapcommon.model;

import android.graphics.Rect;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: com.tplink.libtprobotmapcommon.model.c, reason: from toString */
/* JADX INFO: compiled from: RobotMapViewLayoutParams.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\f\u0010\u000b\u001a\u0004\b\n\u0010\r¨\u0006\u0012"}, d2 = {"Lcom/tplink/libtprobotmapcommon/model/c;", "", "", "toString", "", "hashCode", "other", "", "equals", "Landroid/graphics/Rect;", "a", "Landroid/graphics/Rect;", "b", "()Landroid/graphics/Rect;", "marginRect", "borderLengthRect", "<init>", "(Landroid/graphics/Rect;Landroid/graphics/Rect;)V", "libtprobotmapcommon_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class RobotMapViewLayoutParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final Rect marginRect;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final Rect borderLengthRect;

    public RobotMapViewLayoutParams(Rect rect, Rect rect2) {
        this.marginRect = rect;
        this.borderLengthRect = rect2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Rect getBorderLengthRect() {
        return this.borderLengthRect;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Rect getMarginRect() {
        return this.marginRect;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RobotMapViewLayoutParams)) {
            return false;
        }
        RobotMapViewLayoutParams robotMapViewLayoutParams = (RobotMapViewLayoutParams) other;
        return j.c(this.marginRect, robotMapViewLayoutParams.marginRect) && j.c(this.borderLengthRect, robotMapViewLayoutParams.borderLengthRect);
    }

    public int hashCode() {
        Rect rect = this.marginRect;
        int iHashCode = (rect == null ? 0 : rect.hashCode()) * 31;
        Rect rect2 = this.borderLengthRect;
        return iHashCode + (rect2 != null ? rect2.hashCode() : 0);
    }

    public String toString() {
        return "RobotMapViewLayoutParams(marginRect=" + this.marginRect + ", borderLengthRect=" + this.borderLengthRect + ')';
    }
}
