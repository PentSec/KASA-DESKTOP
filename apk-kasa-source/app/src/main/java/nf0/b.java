package nf0;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import androidx.annotation.NonNull;
import java.security.MessageDigest;

/* JADX INFO: compiled from: BlurTransformation.java */
/* JADX INFO: loaded from: classes5.dex */
public class b extends a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static int f83462d = 25;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static int f83463e = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f83464b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f83465c;

    public b() {
        this(f83462d, f83463e);
    }

    @Override // y.b
    public void b(@NonNull MessageDigest messageDigest) {
        messageDigest.update(("jp.wasabeef.glide.transformations.BlurTransformation.1" + this.f83464b + this.f83465c).getBytes(y.b.f92954a));
    }

    @Override // nf0.a
    protected Bitmap c(@NonNull Context context, @NonNull a0.d dVar, @NonNull Bitmap bitmap, int i11, int i12) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i13 = this.f83465c;
        Bitmap bitmapD = dVar.d(width / i13, height / i13, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapD);
        int i14 = this.f83465c;
        canvas.scale(1.0f / i14, 1.0f / i14);
        Paint paint = new Paint();
        paint.setFlags(2);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        return of0.a.a(bitmapD, this.f83464b, true);
    }

    @Override // y.b
    public boolean equals(Object obj) {
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (bVar.f83464b == this.f83464b && bVar.f83465c == this.f83465c) {
                return true;
            }
        }
        return false;
    }

    @Override // y.b
    public int hashCode() {
        return 737513610 + (this.f83464b * 1000) + (this.f83465c * 10);
    }

    public String toString() {
        return "BlurTransformation(radius=" + this.f83464b + ", sampling=" + this.f83465c + ")";
    }

    public b(int i11) {
        this(i11, f83463e);
    }

    public b(int i11, int i12) {
        this.f83464b = i11;
        this.f83465c = i12;
    }
}
