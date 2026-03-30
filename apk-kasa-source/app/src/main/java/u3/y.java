package u3;

import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.Nullable;
import androidx.databinding.library.baseAdapters.BR;

/* JADX INFO: compiled from: VideoSize.java */
/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final y f90597e = new y(0, 0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final com.google.android.exoplayer2.h<y> f90598f = new com.google.android.exoplayer2.p();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @IntRange(from = 0)
    public final int f90599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @IntRange(from = 0)
    public final int f90600b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @IntRange(from = 0, to = 359)
    public final int f90601c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @FloatRange(from = 0.0d, fromInclusive = false)
    public final float f90602d;

    public y(@IntRange(from = 0) int width, @IntRange(from = 0) int height) {
        this(width, height, 0, 1.0f);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return this.f90599a == yVar.f90599a && this.f90600b == yVar.f90600b && this.f90601c == yVar.f90601c && this.f90602d == yVar.f90602d;
    }

    public int hashCode() {
        return ((((((BR.videoResolution + this.f90599a) * 31) + this.f90600b) * 31) + this.f90601c) * 31) + Float.floatToRawIntBits(this.f90602d);
    }

    public y(@IntRange(from = 0) int width, @IntRange(from = 0) int height, @IntRange(from = 0, to = 359) int unappliedRotationDegrees, @FloatRange(from = 0.0d, fromInclusive = false) float pixelWidthHeightRatio) {
        this.f90599a = width;
        this.f90600b = height;
        this.f90601c = unappliedRotationDegrees;
        this.f90602d = pixelWidthHeightRatio;
    }
}
