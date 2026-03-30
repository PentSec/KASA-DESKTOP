package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.d;
import com.bumptech.glide.load.engine.e;
import d0.n;
import java.io.File;
import java.util.List;

/* JADX INFO: compiled from: ResourceCacheGenerator.java */
/* JADX INFO: loaded from: classes.dex */
class t implements e, d.a<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e.a f2948a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f<?> f2949b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f2950c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f2951d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private y.b f2952e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<d0.n<File, ?>> f2953f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f2954g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private volatile n.a<?> f2955i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private File f2956k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private u f2957o;

    t(f<?> fVar, e.a aVar) {
        this.f2949b = fVar;
        this.f2948a = aVar;
    }

    private boolean d() {
        return this.f2954g < this.f2953f.size();
    }

    @Override // com.bumptech.glide.load.engine.e
    public boolean a() {
        List<y.b> listC = this.f2949b.c();
        boolean z11 = false;
        if (listC.isEmpty()) {
            return false;
        }
        List<Class<?>> listM = this.f2949b.m();
        if (listM.isEmpty()) {
            if (File.class.equals(this.f2949b.q())) {
                return false;
            }
            throw new IllegalStateException("Failed to find any load path from " + this.f2949b.i() + " to " + this.f2949b.q());
        }
        while (true) {
            if (this.f2953f != null && d()) {
                this.f2955i = null;
                while (!z11 && d()) {
                    List<d0.n<File, ?>> list = this.f2953f;
                    int i11 = this.f2954g;
                    this.f2954g = i11 + 1;
                    this.f2955i = list.get(i11).b(this.f2956k, this.f2949b.s(), this.f2949b.f(), this.f2949b.k());
                    if (this.f2955i != null && this.f2949b.t(this.f2955i.f74158c.getDataClass())) {
                        this.f2955i.f74158c.e(this.f2949b.l(), this);
                        z11 = true;
                    }
                }
                return z11;
            }
            int i12 = this.f2951d + 1;
            this.f2951d = i12;
            if (i12 >= listM.size()) {
                int i13 = this.f2950c + 1;
                this.f2950c = i13;
                if (i13 >= listC.size()) {
                    return false;
                }
                this.f2951d = 0;
            }
            y.b bVar = listC.get(this.f2950c);
            Class<?> cls = listM.get(this.f2951d);
            this.f2957o = new u(this.f2949b.b(), bVar, this.f2949b.o(), this.f2949b.s(), this.f2949b.f(), this.f2949b.r(cls), cls, this.f2949b.k());
            File fileB = this.f2949b.d().b(this.f2957o);
            this.f2956k = fileB;
            if (fileB != null) {
                this.f2952e = bVar;
                this.f2953f = this.f2949b.j(fileB);
                this.f2954g = 0;
            }
        }
    }

    @Override // com.bumptech.glide.load.data.d.a
    public void b(Object obj) {
        this.f2948a.c(this.f2952e, obj, this.f2955i.f74158c, DataSource.RESOURCE_DISK_CACHE, this.f2957o);
    }

    @Override // com.bumptech.glide.load.data.d.a
    public void c(@NonNull Exception exc) {
        this.f2948a.b(this.f2957o, exc, this.f2955i.f74158c, DataSource.RESOURCE_DISK_CACHE);
    }

    @Override // com.bumptech.glide.load.engine.e
    public void cancel() {
        n.a<?> aVar = this.f2955i;
        if (aVar != null) {
            aVar.f74158c.cancel();
        }
    }
}
