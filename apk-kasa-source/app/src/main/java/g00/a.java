package g00;

import a0.d;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Shader;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.resource.bitmap.f;
import java.security.MessageDigest;

/* JADX INFO: compiled from: GlideCircleTransform.java */
/* JADX INFO: loaded from: classes6.dex */
public class a extends f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f76265b = getClass().getName();

    private static Bitmap d(d dVar, Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        int iMin = Math.min(bitmap.getWidth(), bitmap.getHeight());
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, (bitmap.getWidth() - iMin) / 2, (bitmap.getHeight() - iMin) / 2, iMin, iMin);
        Bitmap bitmapD = dVar.d(iMin, iMin, Bitmap.Config.ARGB_8888);
        if (bitmapD == null) {
            bitmapD = Bitmap.createBitmap(iMin, iMin, Bitmap.Config.ARGB_8888);
        }
        Canvas canvas = new Canvas(bitmapD);
        Paint paint = new Paint();
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new BitmapShader(bitmapCreateBitmap, tileMode, tileMode));
        paint.setAntiAlias(true);
        float f11 = iMin / 2.0f;
        canvas.drawCircle(f11, f11, f11, paint);
        return bitmapD;
    }

    @Override // y.b
    public void b(@NonNull MessageDigest messageDigest) {
        messageDigest.update(this.f76265b.getBytes(y.b.f92954a));
    }

    @Override // com.bumptech.glide.load.resource.bitmap.f
    protected Bitmap c(d dVar, Bitmap bitmap, int i11, int i12) {
        return d(dVar, bitmap);
    }
}
