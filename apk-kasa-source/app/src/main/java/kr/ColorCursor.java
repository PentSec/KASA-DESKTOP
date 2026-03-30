package kr;

import android.graphics.Rect;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: kr.a, reason: from toString */
/* JADX INFO: compiled from: ColorCursor.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0010¢\u0006\u0004\b\u0016\u0010\u0017J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\u000f\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\"\u0010\u0015\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0011\u001a\u0004\b\t\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lkr/a;", "", "", "toString", "", "hashCode", "other", "", "equals", "a", "I", "b", "()I", "setIndex", "(I)V", FirebaseAnalytics.Param.INDEX, "Landroid/graphics/Rect;", "Landroid/graphics/Rect;", "()Landroid/graphics/Rect;", "setCoordinates", "(Landroid/graphics/Rect;)V", "coordinates", "<init>", "(ILandroid/graphics/Rect;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class ColorCursor {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private int index;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private Rect coordinates;

    public ColorCursor() {
        this(0, null, 3, 0 == true ? 1 : 0);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Rect getCoordinates() {
        return this.coordinates;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getIndex() {
        return this.index;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ColorCursor)) {
            return false;
        }
        ColorCursor colorCursor = (ColorCursor) other;
        return this.index == colorCursor.index && j.c(this.coordinates, colorCursor.coordinates);
    }

    public int hashCode() {
        return (Integer.hashCode(this.index) * 31) + this.coordinates.hashCode();
    }

    public String toString() {
        return "ColorCursor(index=" + this.index + ", coordinates=" + this.coordinates + ')';
    }

    public ColorCursor(int i11, Rect coordinates) {
        j.h(coordinates, "coordinates");
        this.index = i11;
        this.coordinates = coordinates;
    }

    public /* synthetic */ ColorCursor(int i11, Rect rect, int i12, f fVar) {
        this((i12 & 1) != 0 ? 0 : i11, (i12 & 2) != 0 ? new Rect() : rect);
    }
}
