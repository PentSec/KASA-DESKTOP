package kr;

import kotlin.Metadata;

/* JADX INFO: renamed from: kr.b, reason: from toString */
/* JADX INFO: compiled from: ColorSegment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u000e\u001a\u00020\t\u0012\u0006\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u0011J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u000e\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u000f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\f\u0010\u000b\u001a\u0004\b\n\u0010\r¨\u0006\u0012"}, d2 = {"Lkr/b;", "", "", "toString", "", "hashCode", "other", "", "equals", "", "a", "F", "b", "()F", "hue", "colorWheelAngle", "<init>", "(FF)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class ColorSegment {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final float hue;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final float colorWheelAngle;

    public ColorSegment(float f11, float f12) {
        this.hue = f11;
        this.colorWheelAngle = f12;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final float getColorWheelAngle() {
        return this.colorWheelAngle;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final float getHue() {
        return this.hue;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ColorSegment)) {
            return false;
        }
        ColorSegment colorSegment = (ColorSegment) other;
        return Float.compare(this.hue, colorSegment.hue) == 0 && Float.compare(this.colorWheelAngle, colorSegment.colorWheelAngle) == 0;
    }

    public int hashCode() {
        return (Float.hashCode(this.hue) * 31) + Float.hashCode(this.colorWheelAngle);
    }

    public String toString() {
        float f11 = 360;
        return "ColorSegment(Human readable hue=" + (this.hue * f11) + ", colorWheelAngle=" + (this.colorWheelAngle * f11) + ')';
    }
}
