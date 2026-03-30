package nf0;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import java.security.MessageDigest;

/* JADX INFO: compiled from: MaskTransformation.java */
/* JADX INFO: loaded from: classes5.dex */
public class d extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Paint f83466c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f83467b;

    static {
        Paint paint = new Paint();
        f83466c = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    public d(int i11) {
        this.f83467b = i11;
    }

    @Override // y.b
    public void b(@NonNull MessageDigest messageDigest) {
        messageDigest.update(("jp.wasabeef.glide.transformations.MaskTransformation.1" + this.f83467b).getBytes(y.b.f92954a));
    }

    @Override // nf0.a
    protected Bitmap c(@NonNull Context context, @NonNull a0.d dVar, @NonNull Bitmap bitmap, int i11, int i12) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap bitmapD = dVar.d(width, height, Bitmap.Config.ARGB_8888);
        bitmapD.setHasAlpha(true);
        Drawable drawableA = of0.b.a(context.getApplicationContext(), this.f83467b);
        Canvas canvas = new Canvas(bitmapD);
        drawableA.setBounds(0, 0, width, height);
        drawableA.draw(canvas);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, f83466c);
        return bitmapD;
    }

    @Override // y.b
    public boolean equals(Object obj) {
        return (obj instanceof d) && ((d) obj).f83467b == this.f83467b;
    }

    @Override // y.b
    public int hashCode() {
        return (-1949385457) + (this.f83467b * 10);
    }

    public String toString() {
        return "MaskTransformation(maskId=" + this.f83467b + ")";
    }
}
