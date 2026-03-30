package g00;

import a0.d;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.resource.bitmap.f;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import r0.j;

/* JADX INFO: compiled from: GlideRoundTransform.java */
/* JADX INFO: loaded from: classes6.dex */
public class b extends f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f76266b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f76267c = "com. bumptech.glide.transformations.FillSpace";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f76268d = "com. bumptech.glide.transformations.FillSpace".getBytes(y.b.f92954a);

    public b(int i11) {
        this.f76266b = Resources.getSystem().getDisplayMetrics().density * i11;
    }

    private Bitmap d(d dVar, Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        Bitmap bitmapD = dVar.d(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        if (bitmapD == null) {
            return Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        }
        Canvas canvas = new Canvas(bitmapD);
        Paint paint = new Paint(1);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new BitmapShader(bitmap, tileMode, tileMode));
        RectF rectF = new RectF(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight());
        float f11 = this.f76266b;
        canvas.drawRoundRect(rectF, f11, f11, paint);
        return bitmapD;
    }

    @Override // y.b
    public void b(@NonNull MessageDigest messageDigest) {
        messageDigest.update(this.f76268d);
        messageDigest.update(ByteBuffer.allocate(4).putInt((int) this.f76266b).array());
    }

    @Override // com.bumptech.glide.load.resource.bitmap.f
    protected Bitmap c(@NonNull d dVar, @NonNull Bitmap bitmap, int i11, int i12) {
        return d(dVar, bitmap);
    }

    @Override // y.b
    public boolean equals(Object obj) {
        return (obj instanceof b) && this.f76266b == ((b) obj).f76266b;
    }

    @Override // y.b
    public int hashCode() {
        return j.o(-853012345, j.l(this.f76266b));
    }
}
