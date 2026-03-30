package com.tplink.hellotp.ui.datepicker;

import android.graphics.drawable.Drawable;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: com.tplink.hellotp.ui.datepicker.a, reason: from toString */
/* JADX INFO: compiled from: DateIndexAdapterUIConfig.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\u0006\u0010\u000f\u001a\u00020\u0004\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\u000e\u0010\u000bR\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0011\u001a\u0004\b\r\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/tplink/hellotp/ui/datepicker/a;", "", "", "toString", "", "hashCode", "other", "", "equals", "a", "I", "()I", "unSelectedDateTextColor", "b", "c", "unselectedTodayTextColor", "Landroid/graphics/drawable/Drawable;", "Landroid/graphics/drawable/Drawable;", "()Landroid/graphics/drawable/Drawable;", "unselectedTodayBackground", "<init>", "(IILandroid/graphics/drawable/Drawable;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class DateIndexAdapterUIConfig {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final int unSelectedDateTextColor;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final int unselectedTodayTextColor;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final Drawable unselectedTodayBackground;

    public DateIndexAdapterUIConfig(int i11, int i12, Drawable drawable) {
        this.unSelectedDateTextColor = i11;
        this.unselectedTodayTextColor = i12;
        this.unselectedTodayBackground = drawable;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getUnSelectedDateTextColor() {
        return this.unSelectedDateTextColor;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Drawable getUnselectedTodayBackground() {
        return this.unselectedTodayBackground;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getUnselectedTodayTextColor() {
        return this.unselectedTodayTextColor;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DateIndexAdapterUIConfig)) {
            return false;
        }
        DateIndexAdapterUIConfig dateIndexAdapterUIConfig = (DateIndexAdapterUIConfig) other;
        return this.unSelectedDateTextColor == dateIndexAdapterUIConfig.unSelectedDateTextColor && this.unselectedTodayTextColor == dateIndexAdapterUIConfig.unselectedTodayTextColor && j.c(this.unselectedTodayBackground, dateIndexAdapterUIConfig.unselectedTodayBackground);
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.unSelectedDateTextColor) * 31) + Integer.hashCode(this.unselectedTodayTextColor)) * 31;
        Drawable drawable = this.unselectedTodayBackground;
        return iHashCode + (drawable == null ? 0 : drawable.hashCode());
    }

    public String toString() {
        return "DateIndexAdapterUIConfig(unSelectedDateTextColor=" + this.unSelectedDateTextColor + ", unselectedTodayTextColor=" + this.unselectedTodayTextColor + ", unselectedTodayBackground=" + this.unselectedTodayBackground + ')';
    }
}
