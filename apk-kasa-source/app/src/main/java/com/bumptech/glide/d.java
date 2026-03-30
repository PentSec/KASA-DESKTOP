package com.bumptech.glide;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.ArrayMap;
import b0.a;
import b0.i;
import com.bumptech.glide.c;
import com.bumptech.glide.f;
import com.bumptech.glide.manager.i;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: GlideBuilder.java */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.bumptech.glide.load.engine.i f2680c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a0.d f2681d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a0.b f2682e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b0.h f2683f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private c0.a f2684g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private c0.a f2685h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private a.InterfaceC0023a f2686i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private b0.i f2687j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private l0.b f2688k;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    private i.b f2691n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private c0.a f2692o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f2693p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private List<com.bumptech.glide.request.f<Object>> f2694q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Class<?>, j<?, ?>> f2678a = new ArrayMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f.a f2679b = new f.a();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f2689l = 4;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private c.a f2690m = new a();

    /* JADX INFO: compiled from: GlideBuilder.java */
    class a implements c.a {
        a() {
        }

        @Override // com.bumptech.glide.c.a
        @NonNull
        public com.bumptech.glide.request.g build() {
            return new com.bumptech.glide.request.g();
        }
    }

    /* JADX INFO: compiled from: GlideBuilder.java */
    static final class b {
        b() {
        }
    }

    /* JADX INFO: compiled from: GlideBuilder.java */
    public static final class c {
    }

    /* JADX INFO: renamed from: com.bumptech.glide.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: GlideBuilder.java */
    public static final class C0058d {
        private C0058d() {
        }
    }

    @NonNull
    com.bumptech.glide.c a(@NonNull Context context) {
        if (this.f2684g == null) {
            this.f2684g = c0.a.g();
        }
        if (this.f2685h == null) {
            this.f2685h = c0.a.e();
        }
        if (this.f2692o == null) {
            this.f2692o = c0.a.c();
        }
        if (this.f2687j == null) {
            this.f2687j = new i.a(context).a();
        }
        if (this.f2688k == null) {
            this.f2688k = new l0.d();
        }
        if (this.f2681d == null) {
            int iB = this.f2687j.b();
            if (iB > 0) {
                this.f2681d = new a0.j(iB);
            } else {
                this.f2681d = new a0.e();
            }
        }
        if (this.f2682e == null) {
            this.f2682e = new a0.i(this.f2687j.a());
        }
        if (this.f2683f == null) {
            this.f2683f = new b0.g(this.f2687j.d());
        }
        if (this.f2686i == null) {
            this.f2686i = new b0.f(context);
        }
        if (this.f2680c == null) {
            this.f2680c = new com.bumptech.glide.load.engine.i(this.f2683f, this.f2686i, this.f2685h, this.f2684g, c0.a.h(), this.f2692o, this.f2693p);
        }
        List<com.bumptech.glide.request.f<Object>> list = this.f2694q;
        if (list == null) {
            this.f2694q = Collections.emptyList();
        } else {
            this.f2694q = Collections.unmodifiableList(list);
        }
        f fVarB = this.f2679b.b();
        return new com.bumptech.glide.c(context, this.f2680c, this.f2683f, this.f2681d, this.f2682e, new com.bumptech.glide.manager.i(this.f2691n, fVarB), this.f2688k, this.f2689l, this.f2690m, this.f2678a, this.f2694q, fVarB);
    }

    void b(@Nullable i.b bVar) {
        this.f2691n = bVar;
    }
}
