package b0;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import b0.h;
import com.bumptech.glide.load.engine.s;

/* JADX INFO: compiled from: LruResourceCache.java */
/* JADX INFO: loaded from: classes.dex */
public class g extends r0.f<y.b, s<?>> implements h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private h.a f924e;

    public g(long j11) {
        super(j11);
    }

    @Override // b0.h
    @SuppressLint({"InlinedApi"})
    public void a(int i11) {
        if (i11 >= 40) {
            b();
        } else if (i11 >= 20 || i11 == 15) {
            m(h() / 2);
        }
    }

    @Override // b0.h
    @Nullable
    public /* bridge */ /* synthetic */ s c(@NonNull y.b bVar) {
        return (s) super.l(bVar);
    }

    @Override // b0.h
    @Nullable
    public /* bridge */ /* synthetic */ s d(@NonNull y.b bVar, @Nullable s sVar) {
        return (s) super.k(bVar, sVar);
    }

    @Override // b0.h
    public void e(@NonNull h.a aVar) {
        this.f924e = aVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // r0.f
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public int i(@Nullable s<?> sVar) {
        return sVar == null ? super.i(null) : sVar.a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // r0.f
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public void j(@NonNull y.b bVar, @Nullable s<?> sVar) {
        h.a aVar = this.f924e;
        if (aVar == null || sVar == null) {
            return;
        }
        aVar.d(sVar);
    }
}
