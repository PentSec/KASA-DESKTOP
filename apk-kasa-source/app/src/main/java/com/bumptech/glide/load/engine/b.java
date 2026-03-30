package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.d;
import com.bumptech.glide.load.engine.e;
import d0.n;
import java.io.File;
import java.util.List;

/* JADX INFO: compiled from: DataCacheGenerator.java */
/* JADX INFO: loaded from: classes.dex */
class b implements e, d.a<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<y.b> f2827a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f<?> f2828b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e.a f2829c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f2830d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private y.b f2831e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<d0.n<File, ?>> f2832f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f2833g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private volatile n.a<?> f2834i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private File f2835k;

    b(f<?> fVar, e.a aVar) {
        this(fVar.c(), fVar, aVar);
    }

    private boolean d() {
        return this.f2833g < this.f2832f.size();
    }

    @Override // com.bumptech.glide.load.engine.e
    public boolean a() {
        while (true) {
            boolean z11 = false;
            if (this.f2832f != null && d()) {
                this.f2834i = null;
                while (!z11 && d()) {
                    List<d0.n<File, ?>> list = this.f2832f;
                    int i11 = this.f2833g;
                    this.f2833g = i11 + 1;
                    this.f2834i = list.get(i11).b(this.f2835k, this.f2828b.s(), this.f2828b.f(), this.f2828b.k());
                    if (this.f2834i != null && this.f2828b.t(this.f2834i.f74158c.getDataClass())) {
                        this.f2834i.f74158c.e(this.f2828b.l(), this);
                        z11 = true;
                    }
                }
                return z11;
            }
            int i12 = this.f2830d + 1;
            this.f2830d = i12;
            if (i12 >= this.f2827a.size()) {
                return false;
            }
            y.b bVar = this.f2827a.get(this.f2830d);
            File fileB = this.f2828b.d().b(new c(bVar, this.f2828b.o()));
            this.f2835k = fileB;
            if (fileB != null) {
                this.f2831e = bVar;
                this.f2832f = this.f2828b.j(fileB);
                this.f2833g = 0;
            }
        }
    }

    @Override // com.bumptech.glide.load.data.d.a
    public void b(Object obj) {
        this.f2829c.c(this.f2831e, obj, this.f2834i.f74158c, DataSource.DATA_DISK_CACHE, this.f2831e);
    }

    @Override // com.bumptech.glide.load.data.d.a
    public void c(@NonNull Exception exc) {
        this.f2829c.b(this.f2831e, exc, this.f2834i.f74158c, DataSource.DATA_DISK_CACHE);
    }

    @Override // com.bumptech.glide.load.engine.e
    public void cancel() {
        n.a<?> aVar = this.f2834i;
        if (aVar != null) {
            aVar.f74158c.cancel();
        }
    }

    b(List<y.b> list, f<?> fVar, e.a aVar) {
        this.f2830d = -1;
        this.f2827a = list;
        this.f2828b = fVar;
        this.f2829c = aVar;
    }
}
