package k;

import androidx.annotation.Nullable;
import f.p;
import j.l;

/* JADX INFO: compiled from: Repeater.java */
/* JADX INFO: loaded from: classes.dex */
public class f implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f80370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final j.b f80371b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final j.b f80372c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final l f80373d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f80374e;

    public f(String str, j.b bVar, j.b bVar2, l lVar, boolean z11) {
        this.f80370a = str;
        this.f80371b = bVar;
        this.f80372c = bVar2;
        this.f80373d = lVar;
        this.f80374e = z11;
    }

    @Override // k.b
    @Nullable
    public f.c a(com.airbnb.lottie.g gVar, com.airbnb.lottie.model.layer.a aVar) {
        return new p(gVar, aVar, this);
    }

    public j.b b() {
        return this.f80371b;
    }

    public String c() {
        return this.f80370a;
    }

    public j.b d() {
        return this.f80372c;
    }

    public l e() {
        return this.f80373d;
    }

    public boolean f() {
        return this.f80374e;
    }
}
