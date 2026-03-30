package j0;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.s;

/* JADX INFO: compiled from: GifFrameResourceDecoder.java */
/* JADX INFO: loaded from: classes.dex */
public final class f implements y.f<x.a, Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a0.d f79702a;

    public f(a0.d dVar) {
        this.f79702a = dVar;
    }

    @Override // y.f
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public s<Bitmap> b(@NonNull x.a aVar, int i11, int i12, @NonNull y.e eVar) {
        return com.bumptech.glide.load.resource.bitmap.e.d(aVar.e(), this.f79702a);
    }

    @Override // y.f
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull x.a aVar, @NonNull y.e eVar) {
        return true;
    }
}
