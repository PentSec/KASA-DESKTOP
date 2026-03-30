package k0;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.s;
import java.io.ByteArrayOutputStream;

/* JADX INFO: compiled from: BitmapBytesTranscoder.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements e<Bitmap, byte[]> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Bitmap.CompressFormat f80391a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f80392b;

    public a() {
        this(Bitmap.CompressFormat.JPEG, 100);
    }

    @Override // k0.e
    @Nullable
    public s<byte[]> a(@NonNull s<Bitmap> sVar, @NonNull y.e eVar) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        sVar.get().compress(this.f80391a, this.f80392b, byteArrayOutputStream);
        sVar.recycle();
        return new g0.b(byteArrayOutputStream.toByteArray());
    }

    public a(@NonNull Bitmap.CompressFormat compressFormat, int i11) {
        this.f80391a = compressFormat;
        this.f80392b = i11;
    }
}
