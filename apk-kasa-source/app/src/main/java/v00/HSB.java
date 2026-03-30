package v00;

import android.graphics.Color;
import androidx.annotation.ColorInt;
import androidx.annotation.IntRange;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import kotlin.random.Random;

/* JADX INFO: renamed from: v00.a, reason: from toString */
/* JADX INFO: compiled from: ColorSpace.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0086\b\u0018\u0000 \u00032\u00020\u0001:\u0001\u0010B%\u0012\b\b\u0001\u0010\u0016\u001a\u00020\u0007\u0012\b\b\u0001\u0010\u0019\u001a\u00020\u0007\u0012\b\b\u0001\u0010\u001b\u001a\u00020\u0007¢\u0006\u0004\b\u001c\u0010\u001dB\u0011\b\u0016\u0012\u0006\u0010\u001e\u001a\u00020\u0002¢\u0006\u0004\b\u001c\u0010\u001fJ\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0004\u001a\u00020\u0002J\u0006\u0010\u0006\u001a\u00020\u0005J\b\u0010\b\u001a\u00020\u0007H\u0007J\b\u0010\t\u001a\u00020\u0007H\u0007J\t\u0010\u000b\u001a\u00020\nHÖ\u0001J\t\u0010\f\u001a\u00020\u0007HÖ\u0001J\u0013\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\u0016\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u0019\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015R\"\u0010\u001b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0011\u001a\u0004\b\u0010\u0010\u0013\"\u0004\b\u001a\u0010\u0015¨\u0006 "}, d2 = {"Lv00/a;", "", "", "d", "h", "Lv00/b;", "i", "", "f", "g", "", "toString", "hashCode", "other", "", "equals", "a", "I", "b", "()I", "setHue", "(I)V", "hue", "c", "setSaturation", "saturation", "e", DefaultStatesBean.KEY_BRIGHTNESS, "<init>", "(III)V", "hsb", "([F)V", "libbaseui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class HSB {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final HSB f91025e = new HSB(0, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private int hue;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private int saturation;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private int brightness;

    /* JADX INFO: renamed from: v00.a$a, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: ColorSpace.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0003\u001a\u00020\u0002H\u0007R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\b"}, d2 = {"Lv00/a$a;", "", "Lv00/a;", "a", "ZERO", "Lv00/a;", "<init>", "()V", "libbaseui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final HSB a() {
            Random.Companion companion = Random.INSTANCE;
            return new HSB(companion.nextInt(0, 360), companion.nextInt(0, 100), 100);
        }

        private Companion() {
        }
    }

    public HSB(@IntRange(from = 0, to = 360) int i11, @IntRange(from = 0, to = 100) int i12, @IntRange(from = 0, to = 100) int i13) {
        this.hue = i11;
        this.saturation = i12;
        this.brightness = i13;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getBrightness() {
        return this.brightness;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getHue() {
        return this.hue;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getSaturation() {
        return this.saturation;
    }

    public final float[] d() {
        return new float[]{this.hue / 360.0f, this.saturation / 100.0f, this.brightness / 100.0f};
    }

    public final void e(int i11) {
        this.brightness = i11;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HSB)) {
            return false;
        }
        HSB hsb = (HSB) other;
        return this.hue == hsb.hue && this.saturation == hsb.saturation && this.brightness == hsb.brightness;
    }

    @ColorInt
    public final int f() {
        return Color.HSVToColor(new float[]{this.hue, this.saturation / 100.0f, this.brightness / 100.0f});
    }

    @ColorInt
    public final int g() {
        return Color.HSVToColor(new float[]{this.hue, this.saturation / 100.0f, 1.0f});
    }

    public final float[] h() {
        return new float[]{this.hue, this.saturation, this.brightness};
    }

    public int hashCode() {
        return (((Integer.hashCode(this.hue) * 31) + Integer.hashCode(this.saturation)) * 31) + Integer.hashCode(this.brightness);
    }

    public final RGB i() {
        return RGB.INSTANCE.a(g());
    }

    public String toString() {
        return "HSB(hue=" + this.hue + ", saturation=" + this.saturation + ", brightness=" + this.brightness + ')';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public HSB(float[] hsb) {
        j.h(hsb, "hsb");
        float f11 = 100;
        this((int) (hsb[0] * 360), (int) (hsb[1] * f11), (int) (hsb[2] * f11));
    }
}
