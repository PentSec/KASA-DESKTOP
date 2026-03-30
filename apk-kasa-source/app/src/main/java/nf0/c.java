package nf0;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.resource.bitmap.e0;
import java.security.MessageDigest;

/* JADX INFO: compiled from: CropCircleTransformation.java */
/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public class c extends a {
    @Override // y.b
    public void b(@NonNull MessageDigest messageDigest) {
        messageDigest.update("jp.wasabeef.glide.transformations.CropCircleTransformation.1".getBytes(y.b.f92954a));
    }

    @Override // nf0.a
    protected Bitmap c(@NonNull Context context, @NonNull a0.d dVar, @NonNull Bitmap bitmap, int i11, int i12) {
        return e0.d(dVar, bitmap, i11, i12);
    }

    @Override // y.b
    public boolean equals(Object obj) {
        return obj instanceof c;
    }

    @Override // y.b
    public int hashCode() {
        return 1288474723;
    }

    public String toString() {
        return "CropCircleTransformation()";
    }
}
