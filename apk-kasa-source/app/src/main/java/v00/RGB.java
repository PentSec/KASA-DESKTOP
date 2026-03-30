package v00;

import android.graphics.Color;
import androidx.annotation.ColorInt;
import androidx.annotation.IntRange;
import kotlin.Metadata;
import kotlin.jvm.internal.f;

/* JADX INFO: renamed from: v00.b, reason: from toString */
/* JADX INFO: compiled from: ColorSpace.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u0000 \u00042\u00020\u0001:\u0001\rB%\u0012\b\b\u0001\u0010\u0013\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0016\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0019\u001a\u00020\u0005¢\u0006\u0004\b\u001a\u0010\u001bJ\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0004\u001a\u00020\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0007J\t\u0010\b\u001a\u00020\u0007HÖ\u0001J\t\u0010\t\u001a\u00020\u0005HÖ\u0001J\u0013\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\u0013\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u0016\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0012R\"\u0010\u0019\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0018\u0010\u0012¨\u0006\u001c"}, d2 = {"Lv00/b;", "", "Lv00/a;", "c", "d", "", "b", "", "toString", "hashCode", "other", "", "equals", "a", "I", "getRed", "()I", "setRed", "(I)V", "red", "getGreen", "setGreen", "green", "getBlue", "setBlue", "blue", "<init>", "(III)V", "libbaseui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class RGB {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private int red;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private int green;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private int blue;

    /* JADX INFO: renamed from: v00.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ColorSpace.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H\u0007¨\u0006\b"}, d2 = {"Lv00/b$a;", "", "", "color", "Lv00/b;", "a", "<init>", "()V", "libbaseui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final RGB a(@ColorInt int color) {
            return new RGB(Color.red(color), Color.green(color), Color.blue(color));
        }

        private Companion() {
        }
    }

    public RGB(@IntRange(from = 0, to = 255) int i11, @IntRange(from = 0, to = 255) int i12, @IntRange(from = 0, to = 255) int i13) {
        this.red = i11;
        this.green = i12;
        this.blue = i13;
    }

    public static final RGB a(@ColorInt int i11) {
        return INSTANCE.a(i11);
    }

    @ColorInt
    public final int b() {
        return Color.argb(255, this.red, this.green, this.blue);
    }

    public final HSB c() {
        float[] fArr = new float[3];
        Color.colorToHSV(b(), fArr);
        float f11 = 100;
        return new HSB((int) fArr[0], (int) (fArr[1] * f11), (int) (fArr[2] * f11));
    }

    public final HSB d() {
        float[] fArr = new float[3];
        Color.colorToHSV(b(), fArr);
        return new HSB((int) fArr[0], (int) (fArr[1] * 100), 100);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RGB)) {
            return false;
        }
        RGB rgb = (RGB) other;
        return this.red == rgb.red && this.green == rgb.green && this.blue == rgb.blue;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.red) * 31) + Integer.hashCode(this.green)) * 31) + Integer.hashCode(this.blue);
    }

    public String toString() {
        return "RGB(red=" + this.red + ", green=" + this.green + ", blue=" + this.blue + ')';
    }
}
