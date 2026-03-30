package com.airbnb.lottie.model;

import androidx.annotation.ColorInt;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class DocumentData {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2401a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2402b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f2403c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Justification f2404d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2405e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f2406f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f2407g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @ColorInt
    public final int f2408h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @ColorInt
    public final int f2409i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f2410j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f2411k;

    public enum Justification {
        LEFT_ALIGN,
        RIGHT_ALIGN,
        CENTER
    }

    public DocumentData(String str, String str2, float f11, Justification justification, int i11, float f12, float f13, @ColorInt int i12, @ColorInt int i13, float f14, boolean z11) {
        this.f2401a = str;
        this.f2402b = str2;
        this.f2403c = f11;
        this.f2404d = justification;
        this.f2405e = i11;
        this.f2406f = f12;
        this.f2407g = f13;
        this.f2408h = i12;
        this.f2409i = i13;
        this.f2410j = f14;
        this.f2411k = z11;
    }

    public int hashCode() {
        int iHashCode = (((((int) ((((this.f2401a.hashCode() * 31) + this.f2402b.hashCode()) * 31) + this.f2403c)) * 31) + this.f2404d.ordinal()) * 31) + this.f2405e;
        long jFloatToRawIntBits = Float.floatToRawIntBits(this.f2406f);
        return (((iHashCode * 31) + ((int) (jFloatToRawIntBits ^ (jFloatToRawIntBits >>> 32)))) * 31) + this.f2408h;
    }
}
