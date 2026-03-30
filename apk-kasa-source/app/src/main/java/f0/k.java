package f0;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.s;

/* JADX INFO: compiled from: SimpleResource.java */
/* JADX INFO: loaded from: classes.dex */
public class k<T> implements s<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final T f75614a;

    public k(@NonNull T t11) {
        this.f75614a = (T) r0.i.d(t11);
    }

    @Override // com.bumptech.glide.load.engine.s
    public final int a() {
        return 1;
    }

    @Override // com.bumptech.glide.load.engine.s
    @NonNull
    public Class<T> b() {
        return (Class<T>) this.f75614a.getClass();
    }

    @Override // com.bumptech.glide.load.engine.s
    @NonNull
    public final T get() {
        return this.f75614a;
    }

    @Override // com.bumptech.glide.load.engine.s
    public void recycle() {
    }
}
