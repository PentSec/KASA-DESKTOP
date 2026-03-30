package com.bumptech.glide;

import android.content.Context;
import android.content.ContextWrapper;
import android.widget.ImageView;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.c;
import java.util.List;
import java.util.Map;
import o0.l;

/* JADX INFO: compiled from: GlideContext.java */
/* JADX INFO: loaded from: classes.dex */
public class e extends ContextWrapper {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @VisibleForTesting
    static final j<?, ?> f2696k = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a0.b f2697a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Registry f2698b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final o0.g f2699c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c.a f2700d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<com.bumptech.glide.request.f<Object>> f2701e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map<Class<?>, j<?, ?>> f2702f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.bumptech.glide.load.engine.i f2703g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final f f2704h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f2705i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    @GuardedBy("this")
    private com.bumptech.glide.request.g f2706j;

    public e(@NonNull Context context, @NonNull a0.b bVar, @NonNull Registry registry, @NonNull o0.g gVar, @NonNull c.a aVar, @NonNull Map<Class<?>, j<?, ?>> map, @NonNull List<com.bumptech.glide.request.f<Object>> list, @NonNull com.bumptech.glide.load.engine.i iVar, @NonNull f fVar, int i11) {
        super(context.getApplicationContext());
        this.f2697a = bVar;
        this.f2698b = registry;
        this.f2699c = gVar;
        this.f2700d = aVar;
        this.f2701e = list;
        this.f2702f = map;
        this.f2703g = iVar;
        this.f2704h = fVar;
        this.f2705i = i11;
    }

    @NonNull
    public <X> l<ImageView, X> a(@NonNull ImageView imageView, @NonNull Class<X> cls) {
        return this.f2699c.a(imageView, cls);
    }

    @NonNull
    public a0.b b() {
        return this.f2697a;
    }

    public List<com.bumptech.glide.request.f<Object>> c() {
        return this.f2701e;
    }

    public synchronized com.bumptech.glide.request.g d() {
        if (this.f2706j == null) {
            this.f2706j = this.f2700d.build().X();
        }
        return this.f2706j;
    }

    @NonNull
    public <T> j<?, T> e(@NonNull Class<T> cls) {
        j<?, T> jVar = (j) this.f2702f.get(cls);
        if (jVar == null) {
            for (Map.Entry<Class<?>, j<?, ?>> entry : this.f2702f.entrySet()) {
                if (entry.getKey().isAssignableFrom(cls)) {
                    jVar = (j) entry.getValue();
                }
            }
        }
        return jVar == null ? (j<?, T>) f2696k : jVar;
    }

    @NonNull
    public com.bumptech.glide.load.engine.i f() {
        return this.f2703g;
    }

    public f g() {
        return this.f2704h;
    }

    public int h() {
        return this.f2705i;
    }

    @NonNull
    public Registry i() {
        return this.f2698b;
    }
}
