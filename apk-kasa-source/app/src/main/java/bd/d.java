package bd;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import androidx.annotation.ColorInt;
import androidx.core.content.ContextCompat;
import com.bumptech.glide.load.resource.bitmap.f;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: LightingEffectCustomIconTransformation.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 32\u00020\u0001:\u00014B\u001f\u0012\u0006\u0010\u001b\u001a\u00020\u0019\u0012\u000e\b\u0001\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\r0\u001c¢\u0006\u0004\b0\u00101B'\b\u0016\u0012\u0006\u0010\u001b\u001a\u00020\u0019\u0012\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\r0\u001c\u0012\u0006\u0010 \u001a\u00020\u0007¢\u0006\u0004\b0\u00102J\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0002J(\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0014J\u0013\u0010\u0013\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0096\u0002J\b\u0010\u0014\u001a\u00020\rH\u0016J\u0010\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0016R\u0014\u0010\u001b\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001aR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\r0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001dR\u0016\u0010 \u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u001fR\u0016\u0010\"\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010!R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010'\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010+\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010-\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010*R\u0014\u0010/\u001a\u00020\u00028\u0002X\u0082D¢\u0006\u0006\n\u0004\b.\u0010!¨\u00065"}, d2 = {"Lbd/d;", "Lcom/bumptech/glide/load/resource/bitmap/f;", "", "width", "height", "Landroid/graphics/RectF;", "d", "", "e", "La0/d;", "pool", "Landroid/graphics/Bitmap;", "resource", "", "outWidth", "outHeight", "c", "", "o", "equals", "hashCode", "Ljava/security/MessageDigest;", "messageDigest", "Lpf0/j;", "b", "Landroid/content/Context;", "Landroid/content/Context;", "context", "", "Ljava/util/List;", "colors", "Z", "isStaticEffect", "F", "ringWidth", "f", "La0/d;", "g", "Landroid/graphics/RectF;", "rectF", "Landroid/graphics/Paint;", "h", "Landroid/graphics/Paint;", "strokeColor", "i", "primaryPaint", "j", "strokeWidth", "<init>", "(Landroid/content/Context;Ljava/util/List;)V", "(Landroid/content/Context;Ljava/util/List;Z)V", "k", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class d extends f {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f1229l = "javaClass";

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final List<Integer> colors;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean isStaticEffect;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private float ringWidth;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final a0.d pool;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private RectF rectF;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final Paint strokeColor;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final Paint primaryPaint;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final float strokeWidth;

    public d(Context context, @ColorInt List<Integer> colors) {
        j.h(context, "context");
        j.h(colors, "colors");
        this.context = context;
        this.colors = colors;
        a0.d dVarF = com.bumptech.glide.c.c(context).f();
        j.g(dVarF, "get(context).bitmapPool");
        this.pool = dVarF;
        this.rectF = new RectF();
        Paint paint = new Paint();
        this.strokeColor = paint;
        Paint paint2 = new Paint();
        this.primaryPaint = paint2;
        this.strokeWidth = 4.0f;
        paint2.setAntiAlias(true);
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(4.0f);
        paint.setColor(ContextCompat.getColor(context, u7.f.preset_circle_border));
    }

    private final RectF d(float width, float height) {
        if (this.isStaticEffect) {
            float f11 = this.ringWidth;
            return new RectF(f11 / 2.0f, f11 / 2.0f, width - (f11 / 2.0f), height - (f11 / 2.0f));
        }
        float f12 = this.strokeWidth;
        return new RectF(f12, f12, width - f12, height - f12);
    }

    private final boolean e() {
        return !this.isStaticEffect;
    }

    @Override // y.b
    public void b(MessageDigest messageDigest) {
        j.h(messageDigest, "messageDigest");
        String string = this.colors.toString();
        Charset CHARSET = y.b.f92954a;
        j.g(CHARSET, "CHARSET");
        byte[] bytes = string.getBytes(CHARSET);
        j.g(bytes, "this as java.lang.String).getBytes(charset)");
        messageDigest.update(bytes);
    }

    @Override // com.bumptech.glide.load.resource.bitmap.f
    protected Bitmap c(a0.d pool, Bitmap resource, int outWidth, int outHeight) {
        j.h(pool, "pool");
        j.h(resource, "resource");
        int width = resource.getWidth();
        int height = resource.getHeight();
        float f11 = width;
        this.ringWidth = 0.17f * f11;
        this.rectF = d(f11, height);
        if (this.isStaticEffect) {
            this.primaryPaint.setStrokeWidth(this.ringWidth);
            this.primaryPaint.setStyle(Paint.Style.STROKE);
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        j.g(bitmapCreateBitmap, "createBitmap(width, heig… Bitmap.Config.ARGB_8888)");
        Bitmap bitmapD = pool.d(width, height, Bitmap.Config.ARGB_8888);
        if (bitmapD != null) {
            bitmapCreateBitmap = bitmapD;
        }
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        int size = this.colors.size();
        if (!(size > 0)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        float f12 = size;
        float f13 = 360.0f / f12;
        int i11 = 0;
        while (i11 < size) {
            float f14 = (i11 * f13) - 90;
            if (this.colors.get(i11).intValue() == -16777216) {
                this.primaryPaint.setColor(ContextCompat.getColor(this.context, u7.f.color_painting_off_paint_tool_background));
            } else {
                this.primaryPaint.setColor(this.colors.get(i11).intValue());
            }
            if (i11 == size - 1) {
                f13 += 360 - (f13 * f12);
            }
            float f15 = f13;
            canvas.drawArc(this.rectF, f14, f15, e(), this.primaryPaint);
            i11++;
            f13 = f15;
        }
        canvas.drawCircle(this.rectF.centerX(), this.rectF.centerY(), (width / 2) - this.strokeWidth, this.strokeColor);
        return bitmapCreateBitmap;
    }

    @Override // y.b
    public boolean equals(Object o11) {
        return (o11 instanceof d) && this.colors == ((d) o11).colors;
    }

    @Override // y.b
    public int hashCode() {
        return this.colors.hashCode();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public d(Context context, List<Integer> colors, boolean z11) {
        this(context, colors);
        j.h(context, "context");
        j.h(colors, "colors");
        this.isStaticEffect = z11;
    }
}
