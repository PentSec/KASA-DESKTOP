package j0;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.s;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import java.security.MessageDigest;
import r0.i;

/* JADX INFO: compiled from: GifDrawableTransformation.java */
/* JADX INFO: loaded from: classes.dex */
public class e implements y.h<GifDrawable> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final y.h<Bitmap> f79701b;

    public e(y.h<Bitmap> hVar) {
        this.f79701b = (y.h) i.d(hVar);
    }

    @Override // y.h
    @NonNull
    public s<GifDrawable> a(@NonNull Context context, @NonNull s<GifDrawable> sVar, int i11, int i12) {
        GifDrawable gifDrawable = sVar.get();
        s<Bitmap> eVar = new com.bumptech.glide.load.resource.bitmap.e(gifDrawable.e(), com.bumptech.glide.c.c(context).f());
        s<Bitmap> sVarA = this.f79701b.a(context, eVar, i11, i12);
        if (!eVar.equals(sVarA)) {
            eVar.recycle();
        }
        gifDrawable.m(this.f79701b, sVarA.get());
        return sVar;
    }

    @Override // y.b
    public void b(@NonNull MessageDigest messageDigest) {
        this.f79701b.b(messageDigest);
    }

    @Override // y.b
    public boolean equals(Object obj) {
        if (obj instanceof e) {
            return this.f79701b.equals(((e) obj).f79701b);
        }
        return false;
    }

    @Override // y.b
    public int hashCode() {
        return this.f79701b.hashCode();
    }
}
